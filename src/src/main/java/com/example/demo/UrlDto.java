package com.example.demo;

public class UrlDto {
    private String url;
    private String shortUrl;

    public UrlDto() {}

    public UrlDto(String url, String shortUrl) {
        this.url = url;
        this.shortUrl = shortUrl;
    }

    public String getUrl() { return url; }
    public void setUrl(String url) { this.url = url; }
    public String getShortUrl() { return shortUrl; }
    public void setShortUrl(String shortUrl) { this.shortUrl = shortUrl; }
}
