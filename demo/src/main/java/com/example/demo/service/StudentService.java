package com.example.demo.service;

import com.example.demo.model.Student;
import com.example.demo.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {

    @Autowired
    private StudentRepository repository;

    // CREATE
    public Student addStudent(Student student) {
        return repository.save(student);
    }

    // READ
    public List<Student> getAllStudents() {
        return repository.findAll();
    }

    // UPDATE
    public Student updateStudent(Long id, Student student) {

        Student existingStudent = repository.findById(id).orElse(null);

        if (existingStudent != null) {
            existingStudent.setName(student.getName());
            existingStudent.setAge(student.getAge());
            existingStudent.setCourse(student.getCourse());
            existingStudent.setLocation(student.getLocation());
            return repository.save(existingStudent);
        }

        return null;
    }

    // DELETE
    public String deleteStudent(Long id) {
        repository.deleteById(id);
        return "Student Deleted Successfully";
    }
}
