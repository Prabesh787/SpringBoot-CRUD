package com.crud.crudOperations.service.impl;

import com.crud.crudOperations.dto.AddStudentRequestDto;
import com.crud.crudOperations.entity.Student;
import com.crud.crudOperations.repository.StudentRepository;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.data.mongodb.core.aggregation.ArithmeticOperators;
import org.springframework.stereotype.Service;
import com.crud.crudOperations.dto.StudentDto;
import com.crud.crudOperations.service.Studentservice;

import java.util.ArrayList;
import java.util.List;


@Service
@RequiredArgsConstructor
public class StudentServicesImpl implements Studentservice {

//    private final List<StudentDto> students = new ArrayList<>();


    private final StudentRepository studentRepo;
    private final ModelMapper modelMapper;

    @Override
    public List<StudentDto> getAllStudents() {
        List<Student> students = studentRepo.findAll();
        return students.stream()
                .map(student -> new StudentDto(
                        student.getId(),
                        student.getName(),
                        student.getEmail()
                ))
                .toList();
    }

    @Override
    public StudentDto getStudentById(Long id) {
        Student student= studentRepo
                .findById(id)
                .orElseThrow(()-> new IllegalArgumentException("student not found"));
        return modelMapper.map(student, StudentDto.class);
    }


    @Override
    public StudentDto createNewStudent(AddStudentRequestDto addStudentRequestDto){
        Student newStudent= modelMapper.map(addStudentRequestDto, Student.class);
        Student student= studentRepo.save(newStudent);
        return modelMapper.map(student, StudentDto.class);
    }

    @Override
    public void deleteStudentById(Long id){
        if(!studentRepo.existsById(id)){
            throw new IllegalArgumentException("Student does not exists by id: "+id);
        }
        studentRepo.deleteById(id);
    }

    @Override
    public StudentDto updateStudent(Long id, AddStudentRequestDto addStudentRequestDto){
        Student student= studentRepo.findById(id)
                .orElseThrow(()->new IllegalArgumentException("Student not found"));
        modelMapper.map(addStudentRequestDto, student);

        student = studentRepo.save(student);
        return modelMapper.map(student, StudentDto.class);
    }
}
