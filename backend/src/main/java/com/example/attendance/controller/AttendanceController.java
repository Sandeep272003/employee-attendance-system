package com.example.attendance.controller;

import com.example.attendance.model.Attendance;
import com.example.attendance.repository.AttendanceRepository;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/attendance")
public class AttendanceController {
    private final AttendanceRepository repo;
    public AttendanceController(AttendanceRepository repo){ this.repo = repo; }

    @PostMapping("/checkin")
    public Attendance checkIn(@RequestBody Attendance a){
        a.setCheckIn(LocalDateTime.now());
        a.setStatus("PRESENT");
        return repo.save(a);
    }

    @PostMapping("/checkout/{id}")
    public Attendance checkOut(@PathVariable Long id){
        Attendance a = repo.findById(id).orElse(null);
        if(a==null) return null;
        a.setCheckOut(LocalDateTime.now());
        return repo.save(a);
    }

    @GetMapping("/employee/{employeeId}")
    public List<Attendance> forEmployee(@PathVariable Long employeeId){
        return repo.findByEmployeeId(employeeId);
    }
}
