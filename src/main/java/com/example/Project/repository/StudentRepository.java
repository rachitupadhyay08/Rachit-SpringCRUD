package com.example.Project.repository;

import java.util.List;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.example.Project.model.Student;

@Repository
public class StudentRepository {

    private final JdbcTemplate jdbc;

    public StudentRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public int save(Student s) {
        return jdbc.update(
                "INSERT INTO student(name,email,course) VALUES(?,?,?)",
                s.getName(), s.getEmail(), s.getCourse()
        );
    }

    public List<Student> findAll() {
        return jdbc.query("SELECT * FROM student",
                (rs, i) -> new Student(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("email"),
                        rs.getString("course")
                ));
    }

    public Student findById(int id) {
        return jdbc.query("SELECT * FROM student WHERE id=?",
                new Object[]{id},
                (rs, i) -> new Student(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("email"),
                        rs.getString("course")
                )).stream().findFirst().orElse(null);
    }

    public int update(Student s) {
        return jdbc.update(
                "UPDATE student SET name=?, email=?, course=? WHERE id=?",
                s.getName(), s.getEmail(), s.getCourse(), s.getId()
        );
    }

    public int delete(int id) {
        return jdbc.update("DELETE FROM student WHERE id=?", id);
    }
}