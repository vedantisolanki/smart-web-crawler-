package com.ecommerce.store.webcrawler.service;

import com.ecommerce.store.webcrawler.dto.CrawlStats;
import com.ecommerce.store.webcrawler.entity.WebPage;
import com.ecommerce.store.webcrawler.repository.WebPageRepository;
import org.springframework.stereotype.Service;
import com.ecommerce.store.webcrawler.exception.ResourceNotFoundException;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class CrawlService {

    private final WebPageRepository repository;

    public CrawlService(WebPageRepository repository) {
        this.repository = repository;
    }

    // Crawl a webpage
    public String crawl(String url) {

        // Prevent duplicate URLs
        if (repository.existsByUrl(url)) {
            return "URL Already Crawled";
        }

        try {

            HttpClient client = HttpClient.newHttpClient();

            HttpRequest request = HttpRequest.newBuilder()
                    .uri(new URI(url))
                    .build();

            HttpResponse<String> response = client.send(
                    request,
                    HttpResponse.BodyHandlers.ofString()
            );

            String html = response.body();

            String title = extractTitle(html);

            int contentLength = html.length();

            WebPage page = new WebPage();
            page.setUrl(url);
            page.setTitle(title);
            page.setContentLength(contentLength);
            page.setCrawledAt(LocalDateTime.now());

            repository.save(page);

            return "Page Crawled Successfully";

        } catch (Exception e) {
            return "Error: " + e.getMessage();
        }
    }

    // Get all crawled pages
    public List<WebPage> getAllPages() {
        return repository.findAll();
    }

    // Search page by URL
    public WebPage getPage(String url) {

        return repository.findByUrl(url).orElseThrow(
                        () -> new ResourceNotFoundException(
                                "URL Not Found"
                        )
        );
    }

    // Delete page by ID
    public void deletePage(Long id) {

        if (!repository.existsById(id)) {
            throw new ResourceNotFoundException("Page Not Found");
        }
        repository.deleteById(id);
    }

    // Crawl statistics
    public CrawlStats getStats() {

        long totalPages = repository.count();

        return new CrawlStats(totalPages);
    }

    // Extract title from HTML
    private String extractTitle(String html) {

        int start = html.indexOf("<title>");
        int end = html.indexOf("</title>");

        if (start != -1 && end != -1) {
            return html.substring(start + 7, end).trim();
        }

        return "No Title Found";
    }
}