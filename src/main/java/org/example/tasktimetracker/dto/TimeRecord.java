package org.example.tasktimetracker.dto;

import org.example.tasktimetracker.entity.Task;

import java.time.Instant;

public class TimeRecord {
    private Long id;
    private Long employeeId;
    private Task task;
    private Instant startTime;
    private Instant endTime;
    private String description;

    public TimeRecord(Long id, Long employeeId, Task task, Instant startTime, Instant endTime, String description) {
        this.id = id;
        this.employeeId = employeeId;
        this.task = task;
        this.startTime = startTime;
        this.endTime = endTime;
        this.description = description;
    }

    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }
    public Long getEmployeeId() {
        return employeeId;
    }
    public void setEmployeeId(Long employeeId) {
        this.employeeId = employeeId;
    }
    public Task getTask() {
        return task;
    }
    public void setTask(Task task) {
        this.task = task;
    }
    public Instant getStartTime() {
        return startTime;
    }
    public void setStartTime(Instant startTime) {
        this.startTime = startTime;
    }
    public Instant getEndTime() {
        return endTime;
    }
    public void setEndTime(Instant endTime) {
        this.endTime = endTime;
    }
    public String getDescription() {
        return description;
    }
    public void setDescription(String description) {
        this.description = description;
    }
}
