package com.example.attendance.controller;

import com.example.attendance.model.Holiday;
import com.example.attendance.repository.HolidayRepository;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/admin")
public class AdminController {
    private final HolidayRepository repo;
    public AdminController(HolidayRepository repo){ this.repo = repo; }

    @PostMapping("/holiday")
    public Holiday addHoliday(@RequestBody Holiday h){ return repo.save(h); }

    @GetMapping("/holidays")
    public List<Holiday> holidays(){ return repo.findAll(); }
}
