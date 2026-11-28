package com.seacode.enrollment.controller;

import com.seacode.enrollment.dto.EnrollmentDTO;
import com.seacode.enrollment.entity.Enrollment;
import com.seacode.enrollment.service.EnrollmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@CrossOrigin(origins = "http://localhost:5173/")
@RequestMapping("/api/enrollment")
public class EnrollmentController {

    @Autowired private EnrollmentService service;

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody EnrollmentDTO dto) {
        return ResponseEntity.ok(service.register(dto));
    }

    @GetMapping("/health")
    public String health() { return "Enrollment Service OK"; }
}