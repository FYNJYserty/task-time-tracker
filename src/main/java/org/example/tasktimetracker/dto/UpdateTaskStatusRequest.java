package org.example.tasktimetracker.dto;

import jakarta.validation.constraints.NotBlank;

public class UpdateTaskStatusRequest {
    @NotBlank(message = "Field 'status' is required")
    private String status;

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
