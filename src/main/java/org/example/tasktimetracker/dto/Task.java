package org.example.tasktimetracker.dto;

import org.example.tasktimetracker.entity.TimeRecord;

import java.util.LinkedHashSet;
import java.util.Set;

public class Task {
    private long id;
    private String title;
    private String description;
    private String status;
    private Set<TimeRecord> timeRecords = new LinkedHashSet<>();

    public Task(long id, String title, String description, String status, Set<TimeRecord> timeRecords) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.status = status;
        this.timeRecords = timeRecords;
    }

    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }
    public String getTitle() {
        return title;
    }
    public void setTitle(String title) {
        this.title = title;
    }
    public String getDescription() {
        return description;
    }
    public void setDescription(String description) {
        this.description = description;
    }
    public String getStatus() {
        return status;
    }
    public void setStatus(String status) {
        this.status = status;
    }
    public Set<TimeRecord> getTimeRecords() {
        return timeRecords;
    }
    public void setTimeRecords(Set<TimeRecord> timeRecords) {
        this.timeRecords = timeRecords;
    }
}
