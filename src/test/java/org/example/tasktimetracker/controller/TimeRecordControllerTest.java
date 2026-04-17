package org.example.tasktimetracker.controller;

import org.example.tasktimetracker.entity.Task;
import org.example.tasktimetracker.entity.TimeRecord;
import org.example.tasktimetracker.repository.TaskRepository;
import org.example.tasktimetracker.repository.TimeRecordRepository;
import org.example.tasktimetracker.security.JwtService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.time.Instant;
import java.util.List;
import java.util.Optional;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(TimeRecordController.class)
@AutoConfigureMockMvc(addFilters = false)
@Import(ApiExceptionHandler.class)
public class TimeRecordControllerTest {
    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private TimeRecordRepository timeRecordRepository;

    @MockBean
    private TaskRepository taskRepository;

    @MockBean
    private JwtService jwtService;

    @Test
    void createTimeRecordReturnsCreated() throws Exception {
        Task task = new Task();
        task.setId(5L);
        task.setTitle("Task");
        task.setStatus("NEW");

        TimeRecord saved = new TimeRecord();
        saved.setId(33L);
        saved.setTask(task);
        saved.setEmployeeId(101L);
        saved.setStartTime(Instant.parse("2026-01-01T10:00:00Z"));
        saved.setEndTime(Instant.parse("2026-01-01T12:00:00Z"));

        when(taskRepository.findById(5L)).thenReturn(Optional.of(task));
        when(timeRecordRepository.save(any(TimeRecord.class))).thenReturn(saved);

        String body = """
                {
                  "employeeId": 101,
                  "task": {"id": 5},
                  "startTime": "2026-01-01T10:00:00Z",
                  "endTime": "2026-01-01T12:00:00Z",
                  "description": "Work"
                }
                """;

        mockMvc.perform(post("/api/timerecords/create")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(body))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(33))
                .andExpect(jsonPath("$.employeeId").value(101));
    }

    @Test
    void getPeriodReturnsBadRequestWhenToBeforeFrom() throws Exception {
        mockMvc.perform(get("/api/timerecords/period")
                        .param("employeeId", "101")
                        .param("from", "2026-01-01T10:00:00Z")
                        .param("to", "2026-01-01T09:00:00Z"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.message").value("'to' must be after or equal to 'from'"));
    }

    @Test
    void getPeriodReturnsRecords() throws Exception {
        TimeRecord record = new TimeRecord();
        record.setId(1L);
        record.setEmployeeId(101L);
        record.setStartTime(Instant.parse("2026-01-01T10:00:00Z"));
        record.setEndTime(Instant.parse("2026-01-01T11:00:00Z"));

        when(timeRecordRepository.findByEmployeeIdAndStartTimeGreaterThanEqualAndEndTimeLessThanEqual(
                101L,
                Instant.parse("2026-01-01T00:00:00Z"),
                Instant.parse("2026-01-02T00:00:00Z")
        )).thenReturn(List.of(record));

        mockMvc.perform(get("/api/timerecords/period")
                        .param("employeeId", "101")
                        .param("from", "2026-01-01T00:00:00Z")
                        .param("to", "2026-01-02T00:00:00Z"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].id").value(1));
    }
}
