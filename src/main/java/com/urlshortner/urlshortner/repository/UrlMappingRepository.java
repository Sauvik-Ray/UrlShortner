package com.urlshortner.urlshortner.repository;

import com.urlshortner.urlshortner.model.UrlMapping;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;


public interface UrlMappingRepository extends JpaRepository<UrlMapping, Long> {

    Optional<UrlMapping> findByShortId(String shortId);

    boolean existsByShortId(String shortId);
}
