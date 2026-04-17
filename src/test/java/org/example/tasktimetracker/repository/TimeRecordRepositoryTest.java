package org.example.tasktimetracker.repository;

import org.example.tasktimetracker.entity.Task;
import org.example.tasktimetracker.entity.TimeRecord;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.context.TestPropertySource;

import java.time.Instant;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.ANY)
@TestPropertySource(
        properties = {
                "spring.jpa.hibernate.ddl-auto=create-drop",
                "spring.datasource.url=jdbc:h2:mem:timerecordrepo;DB_CLOSE_DELAY=-1;MODE=PostgreSQL;DATABASE_TO_LOWER=TRUE",
                "spring.datasource.driver-class-name=org.h2.Driver",
                "spring.datasource.username=sa",
                "spring.datasource.password="
        }
)
class TimeRecordRepositoryTest {

    @Autowired
    private TimeRecordRepository timeRecordRepository;

    @Autowired
    private TaskRepository taskRepository;

    @Test
    void findByEmployeeAndPeriodReturnsMatches() {
        Task task = new Task();
        task.setTitle("Task");
        task.setDescription("desc");
        task.setStatus("IN_PROGRESS");
        Task savedTask = taskRepository.save(task);

        TimeRecord record = new TimeRecord();
        record.setEmployeeId(42L);
        record.setTask(savedTask);
        record.setStartTime(Instant.parse("2026-01-10T09:00:00Z"));
        record.setEndTime(Instant.parse("2026-01-10T10:00:00Z"));
        record.setDescription("Worked");
        timeRecordRepository.save(record);

        List<TimeRecord> records = timeRecordRepository.findByEmployeeIdAndStartTimeGreaterThanEqualAndEndTimeLessThanEqual(
                42L,
                Instant.parse("2026-01-10T00:00:00Z"),
                Instant.parse("2026-01-10T23:59:59Z")
        );

        assertThat(records).hasSize(1);
        assertThat(records.get(0).getEmployeeId()).isEqualTo(42L);
    }
}
