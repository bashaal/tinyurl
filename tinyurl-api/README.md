# TinyURL API

A simple REST API for shortening URLs, built with Spring Boot and H2 database.

## Features

- Shorten long URLs to 6-character codes
- Redirect via short codes
- In-memory H2 database
- REST API design

## Prerequisites

- Java 17+
- Maven 3.9+
- Docker (optional)

## Local Development

### Run with Maven

```bash
cd tinyurl-api
mvn spring-boot:run
```

Server starts on `http://localhost:8080`

### Run with Docker

```bash
docker build -t tinyurl-api .
docker run -p 8080:8080 tinyurl-api
```

### Run with Docker Compose

```bash
docker-compose up --build
```

## API Endpoints

### Shorten a URL

```bash
curl -X POST http://localhost:8080/api/urls/shorten \
  -H "Content-Type: application/json" \
  -d '{"url":"https://example.com/very/long/path"}'
```

Response:
```json
{
  "code": "a1b2c3",
  "shortUrl": "/a1b2c3"
}
```

### Redirect to Original URL

```bash
curl -i http://localhost:8080/a1b2c3
```

Returns a 302 redirect to the original URL. Non-existent codes return 404.

## Build

```bash
mvn clean package
```

Generates `target/tinyurl-api-0.0.1-SNAPSHOT.jar`

## Testing

```bash
mvn test
```
