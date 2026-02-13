package com.practice.restCrud.rest;

import com.practice.restCrud.entity.Student;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api")
public class StudentRestController {
//Define end point for student to list the Student
  @GetMapping("/student")
    public List<Student> getStudents() {
      List<Student> theStudent = new ArrayList<Student>();
    theStudent.add(new Student("Dhrumil","Patel"));
      theStudent.add(new Student("Akshay","Vaniya"));
      return theStudent;
  }
}
