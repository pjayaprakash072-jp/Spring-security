package com.jp.SpringSecEx.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.security.web.csrf.CsrfToken;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.jp.SpringSecEx.model.Student;

import jakarta.servlet.http.HttpServletRequest;

@RequestMapping
@RestController
public class StudentController {  


  List<Student> students = new ArrayList<>(
    List.of(
      new Student(1, "Ganesh", 90),
      new Student(2, "Gopi", 60),
      new Student(3, "Jp", 50)
    )
  );

  @GetMapping("csrf-token")
  public CsrfToken getCsrfToken(HttpServletRequest request){
    return (CsrfToken) request.getAttribute("_csrf");
  }
  @GetMapping("/students")
  public List<Student> getAllStudents(){
    return students;
  }

  @PostMapping("/students")
  public Student addStudent( @RequestBody Student student){
    students.add(student);
    return student;
  }
  
}
