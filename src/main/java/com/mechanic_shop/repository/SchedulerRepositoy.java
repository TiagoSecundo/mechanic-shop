package com.mechanic_shop.repository;

import com.mechanic_shop.entity.Scheduler;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;

public interface SchedulerRepositoy extends JpaRepository<Scheduler, Long> {
    List<Scheduler> findByServiceAndDateHourScheduledBetween(String service, LocalDateTime startDateHourScheduled, LocalDateTime endDateHourScheduled);
    @Transactional
    void deleteByDateHourScheduledAndClientName(LocalDateTime dateHourScheduled, String clientName);
    List<Scheduler> findByDateHourScheduledBetween(LocalDateTime startDateHourScheduled, LocalDateTime endDateHourScheduled);
    Scheduler findByClientNameAndDateHourScheduled(String clientName, LocalDateTime dateHourScheduled);
}
