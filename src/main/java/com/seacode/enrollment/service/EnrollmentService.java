package com.seacode.enrollment.service;

import com.seacode.enrollment.dto.EnrollmentDTO;
import com.seacode.enrollment.entity.Enrollment;
import com.seacode.enrollment.repository.EnrollmentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class EnrollmentService {

    @Autowired private EnrollmentRepository repo;
    @Autowired private EnrollmentEmailService emailService;

    public Enrollment register(EnrollmentDTO dto) {
        Enrollment e = new Enrollment();
        e.setName(dto.getName());
        e.setPhone(dto.getPhone());
        e.setDegree(dto.getDegree());
        e.setYearOfPassout(dto.getYearOfPassout());
        e.setEmail(dto.getEmail());
        e.setCourse(dto.getCourse());

        Enrollment saved = repo.save(e);

        // Notify company (with student's email & phone)
        emailService.notifyCompany(saved);
        // Notify student
        emailService.notifyStudent(saved);

        return saved;
    }
}