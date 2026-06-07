package com.bootcamp.dbconnect.controller;

import com.bootcamp.dbconnect.model.dto.StudentDto;
import com.bootcamp.dbconnect.service.StudentService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/v1/students")
public class StudentController {

    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @GetMapping(value = "/all")
    public List<StudentDto> getAllStudents() {
        return studentService.getAllStudents();
    }

    @GetMapping("/id")
    public StudentDto getStudentById(@RequestParam Integer id) {
        return studentService.getStudentById(id);
    }

    @PostMapping("save")
    public void saveStudent(@RequestBody StudentDto student) {
        studentService.saveStudent(student);
    }

    @PostMapping("/saveall")
    public void saveAll(@RequestBody List<StudentDto> studentList) {
        studentService.saveAll(studentList);
    }

    @PutMapping("/update")
    public void updateStudent(@RequestBody StudentDto student) {
        studentService.updateStudent(student);
    }

    @DeleteMapping("/delete/{id}")
    public void deleteStudent(@PathVariable Integer id) {
        studentService.deleteStudent(id);
    }
}
