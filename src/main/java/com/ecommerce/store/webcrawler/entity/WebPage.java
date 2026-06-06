package com.ecommerce.store.webcrawler.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
public class WebPage {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true)
    private String url;

    private String title;

    private Integer contentLength;

    private LocalDateTime crawledAt;

    public WebPage() {

    }

    public WebPage(Integer contentLength, LocalDateTime crawledAt, Long id, String title, String url) {
        this.id = id;
        this.url = url;
        this.title = title;
        this.contentLength = contentLength;
        this.crawledAt = crawledAt;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public Integer getContentLength() {
        return contentLength;
    }

    public void setContentLength(Integer contentLength) {
        this.contentLength = contentLength;
    }

    public LocalDateTime getCrawledAt() {
        return crawledAt;
    }

    public void setCrawledAt(LocalDateTime crawledAt) {
        this.crawledAt = crawledAt;
    }

}