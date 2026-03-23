package com.mechanic_shop.service;

import com.mechanic_shop.entity.Scheduler;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import com.mechanic_shop.repository.SchedulerRepositoy;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Objects;

@Service
@RequiredArgsConstructor
public class SchedulerService {
    private final SchedulerRepositoy schedulerRepository;

    public Scheduler createScheduler(Scheduler scheduler) {
        LocalDateTime startDateHourScheduled = scheduler.getDateHourScheduled();
        LocalDateTime endDateHourScheduled = scheduler.getDateHourScheduled().minusHours(1);

        List<Scheduler> existingSchedulers = schedulerRepository.findByServiceAndDateHourScheduledBetween(
                scheduler.getService(), endDateHourScheduled, startDateHourScheduled);
        if (!existingSchedulers.isEmpty()) {throw new IllegalArgumentException("Já existe um agendamento para este serviço nesse horário.");}
        return schedulerRepository.save(scheduler);
    }

    public void deleteScheduler(LocalDateTime dateHourScheduled, String clientName) {
        schedulerRepository.deleteByDateHourScheduledAndClientName(dateHourScheduled, clientName);
    }

    public List <Scheduler> getSchedulersByDate(LocalDate dateHourScheduled) {
        LocalDateTime firstHourDay = dateHourScheduled.atStartOfDay();
        LocalDateTime lastHourDay = dateHourScheduled.atTime(23, 59, 59);
        return schedulerRepository.findByDateHourScheduledBetween(firstHourDay, lastHourDay);
    }

    public Scheduler editScheduler(LocalDateTime dateHourScheduled, String clientName, Scheduler updatedScheduler) {
        Scheduler verifyHourScheduler = schedulerRepository.findByClientNameAndDateHourScheduled(clientName, dateHourScheduled);

        if(Objects.isNull(verifyHourScheduler)){throw new RuntimeException("Horário não está preenchido");}

        updatedScheduler.setId(verifyHourScheduler.getId());
        return schedulerRepository.save(updatedScheduler);
    }
}
