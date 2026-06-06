package com.ecommerce.store.webcrawler.controller;

import com.ecommerce.store.webcrawler.dto.CrawlRequest;
import com.ecommerce.store.webcrawler.dto.CrawlStats;
import com.ecommerce.store.webcrawler.entity.WebPage;
import com.ecommerce.store.webcrawler.service.CrawlService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/crawler")
public class CrawlController {

    private final CrawlService crawlService;

    public CrawlController(CrawlService crawlService) {
        this.crawlService = crawlService;
    }

    @PostMapping
    public String crawl(@RequestBody CrawlRequest request) {
        return crawlService.crawl(request.getUrl());
    }

    @GetMapping("/pages")
    public List<WebPage> getAllPages(){
        return crawlService.getAllPages();
    }

    @GetMapping
    public WebPage getPage(@RequestParam String url){
        return crawlService.getPage(url);
    }

    @DeleteMapping("/{id}")
    public String deletePage(@PathVariable Long id){
        crawlService.deletePage(id);
        return "Deleted Successfully";
    }

    @GetMapping("/stats")
    public CrawlStats getStats(){
        return crawlService.getStats();
    }
}
