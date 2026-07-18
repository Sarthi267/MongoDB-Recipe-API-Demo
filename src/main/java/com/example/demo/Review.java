package com.example.demo;

public record Review(
    String title,
    String author,
    int rating,
    String comment
) {
}
