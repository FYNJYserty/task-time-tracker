package org.example.tasktimetracker.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;

import java.time.Instant;

public class CreateTimeRecordRequest {
    @NotNull(message = "Field 'employeeId' is required")
    private Long employeeId;

    @NotNull(message = "Field 'startTime' is required")
    private Instant startTime;

    @NotNull(message = "Field 'endTime' is required")
    private Instant endTime;

    private String description;

    @NotNull(message = "Field 'task' is required")
    @Valid
    private TaskRefRequest task;

    public Long getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(Long employeeId) {
        this.employeeId = employeeId;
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

    public TaskRefRequest getTask() {
        return task;
    }

    public void setTask(TaskRefRequest task) {
        this.task = task;
    }
}
