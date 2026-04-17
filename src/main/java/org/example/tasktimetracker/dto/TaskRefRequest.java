package org.example.tasktimetracker.dto;

import jakarta.validation.constraints.NotNull;

public class TaskRefRequest {
    @NotNull(message = "Field 'task.id' is required")
    private Long id;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }
}
