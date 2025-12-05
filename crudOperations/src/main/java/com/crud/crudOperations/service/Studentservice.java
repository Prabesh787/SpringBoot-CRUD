package com.crud.crudOperations.service;

import com.crud.crudOperations.dto.AddStudentRequestDto;
import com.crud.crudOperations.dto.StudentDto;
import com.crud.crudOperations.entity.Student;

import java.util.List;

public interface Studentservice {

    List<StudentDto> getAllStudents();

    StudentDto getStudentById(Long id);

    StudentDto createNewStudent(AddStudentRequestDto addStudentRequestDto);

    default void deleteStudentById(Long id){}

    StudentDto updateStudent(Long id, AddStudentRequestDto addStudentRequestDto);
}
