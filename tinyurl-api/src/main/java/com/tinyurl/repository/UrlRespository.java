package com.tinyurl.repository;

import com.tinyurl.model.ShortenedUrl;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface UrlRespository extends JpaRepository<ShortenedUrl, Long> {
	Optional<ShortenedUrl> findByCode(String code);
}
