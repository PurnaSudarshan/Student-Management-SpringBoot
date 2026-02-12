package com.example.demo.service;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.Entity.Student;
import com.example.demo.Repository.StudentRepository;

@Service
public class StuServer {

    @Autowired
    private StudentRepository repo;

    public void CreatStudent(Student s) {
        repo.save(s);
    }

    public Student getStudent(int roll) {
        return repo.findById(roll).orElse(null);
    }

    public List<Student> getAllStudent() {
        return repo.findAll();
    }

    public void updateStudent(Student s) {
        repo.save(s);
    }

    public void deleteStudent(int roll) {
        repo.deleteById(roll);
    }
    
    public Student getbyname(String name) {
    	 Student s = repo.findByName(name);
    	 return s;
    }
}
