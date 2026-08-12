package com.tinyurl.controller;

import com.tinyurl.model.ShortenedUrl;
import com.tinyurl.service.UrlService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;

@RestController
@RequestMapping("/api/urls")
public class UrlController {
	private final UrlService service;

	public UrlController(UrlService service) {
		this.service = service;
	}

	record ShortenRequest(String url) {}
	record ShortenResponse(String code, String shortUrl) {}

	@PostMapping("/shorten")
	public ResponseEntity<ShortenResponse> shorten(@RequestBody ShortenRequest req) {
		ShortenedUrl e = service.shorten(req.url());
		String shortUrl = "/" + e.getCode();
		return ResponseEntity.ok(new ShortenResponse(e.getCode(), shortUrl));
	}

	@GetMapping("/{code}")
	public ResponseEntity<?> redirect(@PathVariable String code) {
		return service.findByCode(code)
				.map(s -> ResponseEntity.status(302).location(URI.create(s.getOriginalUrl())).build())
				.orElseGet(() -> ResponseEntity.notFound().build());
	}
}
