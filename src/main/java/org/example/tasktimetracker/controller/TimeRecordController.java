package org.example.tasktimetracker.controller;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import org.example.tasktimetracker.dto.CreateTimeRecordRequest;
import org.example.tasktimetracker.entity.Task;
import org.example.tasktimetracker.entity.TimeRecord;
import org.example.tasktimetracker.repository.TaskRepository;
import org.example.tasktimetracker.repository.TimeRecordRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.server.ResponseStatusException;

import java.time.Instant;
import java.util.List;

@RestController
@Validated
@RequestMapping("/api/timerecords")
public class TimeRecordController {
    @Autowired
    private TimeRecordRepository timeRecordRepository; // Time record repository
    @Autowired
    private TaskRepository taskRepository; // Task repository

    // Get methods
    /**
     * Get all records
     * @return
     */
    @GetMapping(produces = "application/json")
    public List<TimeRecord> getTimeRecords() {
        return timeRecordRepository.findAll();
    }

    /**
     * Get employee time records for period
     * @param employeeId
     * @param from
     * @param to
     * @return
     */
    @GetMapping(value = "/period", produces = "application/json")
    public List<TimeRecord> getEmployeeTimeRecordsForPeriod(
            @NotNull @RequestParam Long employeeId,
            @NotNull @RequestParam String from,
            @NotNull @RequestParam String to
    ) {
        Instant fromTime = Instant.parse(from);
        Instant toTime = Instant.parse(to);

        if (toTime.isBefore(fromTime)) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "'to' must be after or equal to 'from'");
        }

        return timeRecordRepository.findByEmployeeIdAndStartTimeGreaterThanEqualAndEndTimeLessThanEqual(
                employeeId,
                fromTime,
                toTime
        );
    }

    // Post methods
    /**
     * Create time record for task
     * @param timeRecordRequest
     * @return
     */
    @PostMapping(value = "/create", consumes = "application/json", produces = "application/json")
    public ResponseEntity<TimeRecord> createTimeRecord(@Valid @RequestBody CreateTimeRecordRequest timeRecordRequest) {
        Task task = taskRepository.findById(timeRecordRequest.getTask().getId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Task not found"));

        if (timeRecordRequest.getEndTime().isBefore(timeRecordRequest.getStartTime())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "'endTime' must be after or equal to 'startTime'");
        }

        TimeRecord timeRecord = new TimeRecord();
        timeRecord.setEmployeeId(timeRecordRequest.getEmployeeId());
        timeRecord.setStartTime(timeRecordRequest.getStartTime());
        timeRecord.setEndTime(timeRecordRequest.getEndTime());
        timeRecord.setDescription(timeRecordRequest.getDescription());
        timeRecord.setTask(task);

        TimeRecord createdRecord = timeRecordRepository.save(timeRecord);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdRecord);
    }
}
