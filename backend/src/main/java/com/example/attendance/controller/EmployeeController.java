package com.example.attendance.controller;

import com.example.attendance.model.Employee;
import com.example.attendance.service.EmployeeService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/employees")
public class EmployeeController {
    private final EmployeeService svc;
    public EmployeeController(EmployeeService svc){ this.svc = svc; }

    @GetMapping
    public List<Employee> all(){ return svc.findAll(); }

    @PostMapping
    public Employee create(@RequestBody Employee e){ return svc.save(e); }

    @GetMapping("/{id}")
    public Employee get(@PathVariable Long id){ return svc.findById(id).orElse(null); }

    @PutMapping("/{id}")
    public Employee update(@PathVariable Long id, @RequestBody Employee e){
        e.setId(id);
        return svc.save(e);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id){ svc.delete(id); }
}
