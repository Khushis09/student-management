package com.example.studentmanagement.service;

import com.example.studentmanagement.model.Student;
import com.example.studentmanagement.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {

    private final StudentRepository repo;

    public List<Student> getAll() {
        return repo.findAll();
    }

    public StudentService(StudentRepository repo) {
        this.repo = repo;
    }

    public List<Student> search(String keyword) {
        return repo.findByNameContainingIgnoreCase(keyword);
    }

    public void save(Student s) {
        repo.save(s);
    }

    public Student get(Long id) {
        return repo.findById(id).orElse(null);
    }

    public void delete(Long id) {
        repo.deleteById(id);
    }
}

