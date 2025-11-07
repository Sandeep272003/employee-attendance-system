package com.example.attendance.controller;

import com.example.attendance.model.LeaveRequest;
import com.example.attendance.repository.LeaveRequestRepository;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/leaves")
public class LeaveController {
    private final LeaveRequestRepository repo;
    public LeaveController(LeaveRequestRepository repo){ this.repo = repo; }

    @PostMapping
    public LeaveRequest request(@RequestBody LeaveRequest r){
        r.setStatus("PENDING");
        return repo.save(r);
    }

    @GetMapping("/employee/{employeeId}")
    public List<LeaveRequest> forEmployee(@PathVariable Long employeeId){
        return repo.findByEmployeeId(employeeId);
    }

    @GetMapping("/pending")
    public List<LeaveRequest> pending(){ return repo.findByStatus("PENDING"); }

    @PostMapping("/approve/{id}")
    public LeaveRequest approve(@PathVariable Long id){
        var r = repo.findById(id).orElse(null);
        if(r==null) return null;
        r.setStatus("APPROVED");
        return repo.save(r);
    }

    @PostMapping("/reject/{id}")
    public LeaveRequest reject(@PathVariable Long id){
        var r = repo.findById(id).orElse(null);
        if(r==null) return null;
        r.setStatus("REJECTED");
        return repo.save(r);
    }
}
