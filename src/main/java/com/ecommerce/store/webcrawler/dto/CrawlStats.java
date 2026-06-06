package com.ecommerce.store.webcrawler.dto;

public class CrawlStats {
    private long totalPages;

    public CrawlStats(long totalPages) {
        this.totalPages = totalPages;
    }

    public long getTotalPages() {
        return totalPages;
    }
}
