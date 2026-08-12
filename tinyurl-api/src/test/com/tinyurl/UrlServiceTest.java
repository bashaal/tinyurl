package com.tinyurl;

import com.tinyurl.model.ShortenedUrl;
import com.tinyurl.repository.UrlRespository;
import com.tinyurl.service.UrlService;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

public class UrlServiceTest {
	@Test
	void shortenAndFind() {
		UrlRespository repo = Mockito.mock(UrlRespository.class);
		UrlService service = new UrlService(repo);

		Mockito.when(repo.findByCode(Mockito.anyString())).thenReturn(Optional.empty());
		Mockito.when(repo.save(Mockito.any())).thenAnswer(i -> i.getArguments()[0]);

		ShortenedUrl s = service.shorten("https://example.com");
		assertNotNull(s.getCode());
		assertEquals("https://example.com", s.getOriginalUrl());
	}
}
