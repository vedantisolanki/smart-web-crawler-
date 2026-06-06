package com.ecommerce.store.webcrawler.repository;

import com.ecommerce.store.webcrawler.entity.WebPage;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface WebPageRepository extends JpaRepository<WebPage,Long>{
    Optional<WebPage> findByUrl(String url);
    boolean existsByUrl(String url);
}
