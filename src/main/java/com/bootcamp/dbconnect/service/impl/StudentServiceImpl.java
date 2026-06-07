package com.bootcamp.dbconnect.service.impl;

import com.bootcamp.dbconnect.model.dto.StudentDto;
import com.bootcamp.dbconnect.model.entity.StudentEntity;
import com.bootcamp.dbconnect.repository.StudentRepository;
import com.bootcamp.dbconnect.service.StudentService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.NoSuchElementException;

@RequiredArgsConstructor
@Service
public class StudentServiceImpl implements StudentService {

    private final StudentRepository studentRepository;

    @Override
    public List<StudentDto> getAllStudents() {
        return mapToStudentEntity();
    }

    @Override
    public StudentDto getStudentById(Integer id) {
        StudentEntity found =studentRepository.findStudentEntityById(id)
                .orElseThrow(() ->new NoSuchElementException("Student not found"));
        return new StudentDto(found.getId(), found.getName(), found.getSurname());
    }

    public void saveStudent(StudentDto student) {
        studentRepository.save(StudentEntity.builder()
                .id(student.id())
                .name(student.name())
                .surname(student.surname())
                .build());
    }

    @Override
    public void saveAll(List<StudentDto> studentList) {
        studentRepository.saveAll(studentList.stream()
                .map(studentDto -> StudentEntity.builder()
                        .id(studentDto.id())
                        .name(studentDto.name())
                        .surname(studentDto.surname())
                        .build())
                .toList());
    }

    @Override
    public void updateStudent(StudentDto student) {
        StudentEntity entityForUpdate =studentRepository.findStudentEntityById(student.id())
                .orElseThrow(() ->new NoSuchElementException("Student not found"));

        entityForUpdate.setName(student.name());
        entityForUpdate.setSurname(student.surname());

        studentRepository.save(entityForUpdate);
    }

    @Override
    public void deleteStudent(Integer id) {
        studentRepository.deleteById(id);
    }


    private List<StudentDto> mapToStudentEntity() {
        return studentRepository.findAll().stream()
                .map(entity -> StudentDto.builder()
                        .name(entity.getName())
                        .surname(entity.getSurname())
                        .build())
                .toList();
    }
}
