package org.example.tasktimetracker.repository;

import org.example.tasktimetracker.entity.TimeRecord;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.Instant;
import java.util.List;

@Repository
public interface TimeRecordRepository extends JpaRepository<TimeRecord, Long> {
    List<TimeRecord> findByEmployeeIdAndStartTimeGreaterThanEqualAndEndTimeLessThanEqual(
            Long employeeId,
            Instant startTime,
            Instant endTime
    );

    List<TimeRecord> findByTaskId(Long taskId);
}
