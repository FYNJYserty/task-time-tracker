package org.example.tasktimetracker.entity;

import org.junit.jupiter.api.Test;

import java.time.Instant;

import static org.assertj.core.api.Assertions.assertThat;

public class TimeRecordTest {
    @Test
    void settersAndGettersWork() {
        Task task = new Task();
        task.setId(2L);

        TimeRecord record = new TimeRecord();
        record.setId(10L);
        record.setEmployeeId(5L);
        record.setTask(task);
        record.setStartTime(Instant.parse("2026-01-01T10:00:00Z"));
        record.setEndTime(Instant.parse("2026-01-01T11:00:00Z"));
        record.setDescription("Work");

        assertThat(record.getId()).isEqualTo(10L);
        assertThat(record.getEmployeeId()).isEqualTo(5L);
        assertThat(record.getTask().getId()).isEqualTo(2L);
        assertThat(record.getDescription()).isEqualTo("Work");
    }
}
