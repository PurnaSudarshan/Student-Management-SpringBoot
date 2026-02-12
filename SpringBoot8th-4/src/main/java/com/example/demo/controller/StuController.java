package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.Entity.Student;
import com.example.demo.service.StuServer;

@RestController
public class StuController {
	@Autowired
	StuServer ss;
	
	@PostMapping("/creat")
	public String Creat(@RequestBody Student st) {
		ss.CreatStudent(st);
		return "student got inserted";
	}
	
	@GetMapping("/get/{roll}")
	public Student get(@PathVariable int roll) {
		 return ss.getStudent(roll);		
	}
	
	@GetMapping("/getall")
	public List<Student> getAll() {
		return ss.getAllStudent();
		
	}
	
	@PutMapping("/update/{roll}")
	public String update(@PathVariable int roll,@RequestBody Student st) {
		st.setRoll(roll);
		ss.updateStudent(st);
		return "student is updated";
	}
	
	@DeleteMapping("/delete/{roll}")
	public String delete(@PathVariable int  roll) {
		ss.deleteStudent(roll);
		return "student got deleted";
	}
	
	@GetMapping("/getname/{name}")
	public Student stu(@PathVariable String name) {
		return ss.getbyname(name);
		
			}
	
}
