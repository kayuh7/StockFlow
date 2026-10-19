package com.example.inventory.model;

import java.time.LocalDateTime;

public abstract class Report {

    private String title;
    private LocalDateTime generatedAt;

    public Report(String title) {
        this.title = title;
        this.generatedAt = LocalDateTime.now();
    }

    public String getTitle() {
        return title;
    }

    public LocalDateTime getGeneratedAt() {
        return generatedAt;
    }

    public abstract String generateSummary();
}