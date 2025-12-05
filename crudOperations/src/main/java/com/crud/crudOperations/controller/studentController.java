package com.crud.crudOperations.controller;

import com.crud.crudOperations.dto.AddStudentRequestDto;
import com.crud.crudOperations.dto.StudentDto;
import com.crud.crudOperations.service.Studentservice;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequiredArgsConstructor
public class studentController {


//    private final StudentRepository studentRepository;
//    public studentController(StudentRepository studentRepository){
//        this.studentRepository= studentRepository;
//    }

    private final Studentservice studentservices;

    // GET all students
    @GetMapping("/students")
    public List<StudentDto> getAllStudents() {
        return studentservices.getAllStudents();
    }

    @GetMapping("/students/{id}")
    public StudentDto getStudentById(@PathVariable long id){
        return studentservices.getStudentById(id);
    }

    @PostMapping("/students")
    public ResponseEntity<StudentDto>  createNewStudent(@RequestBody AddStudentRequestDto addStudentRequestDto){
        return ResponseEntity.status(HttpStatus.CREATED).body(studentservices.createNewStudent(addStudentRequestDto));
    }

    @DeleteMapping("/students/{id}")
    public ResponseEntity<Void> deleteStudent(@PathVariable Long id){
        studentservices.deleteStudentById(id);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("students/{id}")
    public ResponseEntity<StudentDto> updateStudent(@PathVariable Long id, @RequestBody AddStudentRequestDto addStudentRequestDto){
        return ResponseEntity.ok(studentservices.updateStudent(id, addStudentRequestDto));
    }
}
