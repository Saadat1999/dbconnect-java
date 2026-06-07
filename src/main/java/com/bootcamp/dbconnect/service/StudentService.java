package com.bootcamp.dbconnect.service;

import com.bootcamp.dbconnect.model.dto.StudentDto;

import java.util.List;

public interface StudentService {
    List<StudentDto> getAllStudents();
    StudentDto getStudentById(Integer id);
    void saveStudent(StudentDto student);
    void saveAll(List<StudentDto> studentList);
    void updateStudent(StudentDto student);
    void deleteStudent(Integer id);
}
