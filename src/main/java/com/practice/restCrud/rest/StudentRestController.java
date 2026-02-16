package com.practice.restCrud.rest;

import com.practice.restCrud.entity.Student;
import jakarta.annotation.PostConstruct;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api")
public class StudentRestController {

  private List<Student> theStudent;


  @PostConstruct
  public void loadData(){

     theStudent = new ArrayList<Student>();
    theStudent.add(new Student("Dhrumil","Patel"));
    theStudent.add(new Student("Akshay","Vaniya"));
    theStudent.add(new Student("Jigar","Dabhi"));

  }
//Define end point for student to list the Student
  @GetMapping("/student")
    public List<Student> getStudents() {
      return theStudent;
  }
  @GetMapping("/student/{studentId}")
  public Student getStudent(@PathVariable int studentId){

    // check thw student ud
    if(studentId>=theStudent.size() || studentId<0){
      throw new StudentNotFoundException("Student id Not Found:  " +studentId);

    }

    return theStudent.get(studentId);
  }



}
