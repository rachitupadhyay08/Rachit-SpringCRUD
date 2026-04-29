package com.example.Project.service;

import com.example.Project.model.Student;
import com.example.Project.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {

    private final StudentRepository repo;

    public StudentService(StudentRepository repo) {
        this.repo = repo;
    }

    public void add(Student s) { repo.save(s); }

    public List<Student> getAll() { return repo.findAll(); }

    public Student getById(int id) { return repo.findById(id); }

    public void update(Student s) { repo.update(s); }

    public void delete(int id) { repo.delete(id); }
}