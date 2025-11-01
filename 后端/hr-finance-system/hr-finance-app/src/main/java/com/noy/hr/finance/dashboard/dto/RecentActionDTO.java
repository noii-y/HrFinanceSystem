package com.noy.hr.finance.dashboard.dto;

import java.time.Instant;

public class RecentActionDTO {
    private Long id;
    private String title;
    private String description;
    private Instant time;
    private String type; // salary/social/finance/organization

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public Instant getTime() { return time; }
    public void setTime(Instant time) { this.time = time; }

    public String getType() { return type; }
    public void setType(String type) { this.type = type; }
}