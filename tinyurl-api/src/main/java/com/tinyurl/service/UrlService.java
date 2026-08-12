package com.tinyurl.service;

import com.tinyurl.model.ShortenedUrl;
import com.tinyurl.repository.UrlRespository;
import com.tinyurl.utils.UrlEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UrlService {
	private final UrlRespository repository;

	public UrlService(UrlRespository repository) {
		this.repository = repository;
	}

	public ShortenedUrl shorten(String originalUrl) {
		String code;
		do {
			code = UrlEncoder.generate(6);
		} while (repository.findByCode(code).isPresent());

		ShortenedUrl entity = new ShortenedUrl(code, originalUrl);
		return repository.save(entity);
	}

	public Optional<ShortenedUrl> findByCode(String code) {
		return repository.findByCode(code);
	}
}
