package com.example.demo.controller;

import com.example.demo.entity.Schedule;
import com.example.demo.repository.ScheduleRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api/schedules")
class ScheduleController {

    private final ScheduleRepository scheduleRepository;

    public ScheduleController(ScheduleRepository scheduleRepository) {
        this.scheduleRepository = scheduleRepository;
    }

    // ===== LẤY TẤT CẢ LỊCH =====
    @GetMapping
    public List<Schedule> getAllSchedules() {
        return scheduleRepository.findAll();
    }

    // ===== THÊM LỊCH =====
    @PostMapping("/add")
    public String addSchedule(@RequestBody Schedule schedule) {

        scheduleRepository.save(schedule);

        return "Add schedule success";
    }

    // ===== XÓA LỊCH =====
    @DeleteMapping("/delete/{id}")
    public String deleteSchedule(@PathVariable Long id) {

        if (!scheduleRepository.existsById(id)) {
            return "Schedule not found";
        }

        scheduleRepository.deleteById(id);

        return "Delete schedule success";
    }

    // ===== LẤY LỊCH THEO MOVIE =====
    @GetMapping("/movie/{movieId}")
    public List<Schedule> getSchedulesByMovie(@PathVariable Long movieId) {
        return scheduleRepository.findByMovieId(movieId);
    }
}