package org.example.tasktimetracker.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.example.tasktimetracker.entity.Task;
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

import java.util.Optional;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.patch;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(TaskController.class)
@AutoConfigureMockMvc(addFilters = false)
@Import(ApiExceptionHandler.class)
public class TaskControllerTest {
    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockBean
    private TaskRepository taskRepository;

    @MockBean
    private TimeRecordRepository timeRecordRepository;

    @MockBean
    private JwtService jwtService;

    @Test
    void createTaskReturnsCreated() throws Exception {
        Task task = new Task();
        task.setId(10L);
        task.setTitle("New task");
        task.setStatus("NEW");

        when(taskRepository.save(any(Task.class))).thenReturn(task);

        String body = """
                {
                  "title": "New task",
                  "description": "desc",
                  "status": "NEW"
                }
                """;

        mockMvc.perform(post("/api/tasks/create")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(body))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(10))
                .andExpect(jsonPath("$.title").value("New task"));
    }

    @Test
    void getTaskByIdReturnsNotFoundWhenMissing() throws Exception {
        when(taskRepository.findById(999L)).thenReturn(Optional.empty());

        mockMvc.perform(get("/api/tasks/999"))
                .andExpect(status().isNotFound());
    }

    @Test
    void updateStatusReturnsBadRequestForInvalidStatus() throws Exception {
        Task existing = new Task();
        existing.setId(1L);
        existing.setStatus("NEW");
        when(taskRepository.findById(1L)).thenReturn(Optional.of(existing));

        mockMvc.perform(patch("/api/tasks/1/status")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(new StatusPayload("INVALID"))))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.message").value("Field 'status' must be one of: NEW, IN_PROGRESS, DONE"));
    }

    private record StatusPayload(String status) {
    }
}
