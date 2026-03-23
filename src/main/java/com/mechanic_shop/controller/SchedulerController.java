package com.mechanic_shop.controller;

import com.mechanic_shop.entity.Scheduler;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.mechanic_shop.service.SchedulerService;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/schedulers")
@RequiredArgsConstructor
public class SchedulerController {
    private final SchedulerService schedulerService;

    @PostMapping
    public ResponseEntity<Scheduler> saveScheduler(@RequestBody Scheduler scheduler){
        return ResponseEntity.accepted().body(schedulerService.createScheduler(scheduler));
    }

    @DeleteMapping
    public ResponseEntity<Void> deleteScheduler(@RequestParam String clientName, @RequestParam String dateHourScheduled){
        schedulerService.deleteScheduler(LocalDateTime.parse(dateHourScheduled), clientName);
        return ResponseEntity.noContent().build();
    }

    @GetMapping
    public ResponseEntity<List<Scheduler>> getSchedulersByDate(@RequestParam LocalDate date){
        return ResponseEntity.ok().body(schedulerService.getSchedulersByDate(date));
    }

    @PutMapping
    public ResponseEntity<Scheduler> editScheduler(@RequestBody Scheduler updatedScheduler, @RequestParam String clientName, @RequestParam LocalDateTime dateHourScheduled){
        return ResponseEntity.ok().body(schedulerService.editScheduler(dateHourScheduled, clientName, updatedScheduler));
    }
}
