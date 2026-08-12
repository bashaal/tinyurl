package com.tinyurl.model;

import jakarta.persistence.*;
import java.time.Instant;

@Entity
public class ShortenedUrl {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@Column(nullable = false, unique = true)
	private String code;

	@Column(nullable = false, length = 2048)
	private String originalUrl;

	private Instant createdAt = Instant.now();

	public ShortenedUrl() {}

	public ShortenedUrl(String code, String originalUrl) {
		this.code = code;
		this.originalUrl = originalUrl;
		this.createdAt = Instant.now();
	}

	public Long getId() { return id; }
	public String getCode() { return code; }
	public void setCode(String code) { this.code = code; }
	public String getOriginalUrl() { return originalUrl; }
	public void setOriginalUrl(String originalUrl) { this.originalUrl = originalUrl; }
	public Instant getCreatedAt() { return createdAt; }
	public void setCreatedAt(Instant createdAt) { this.createdAt = createdAt; }
}
