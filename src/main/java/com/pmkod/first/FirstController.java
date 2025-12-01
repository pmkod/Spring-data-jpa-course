package com.pmkod.first;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@RestController
public class FirstController {

    private final StudentRepository studentRepository;

    public FirstController(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    @PostMapping("/students")
    public Student post(@RequestBody Student student) {

        return studentRepository.save(student);

    }

    @GetMapping("/students")
    public List<Student> findAll() {

        return studentRepository.findAll();

    }

    @GetMapping("/students/{student-id}")
    public Student findStudentById(@PathVariable("student-id") Integer studentId) {

        return studentRepository.findById(studentId).orElseThrow();

    }

    @GetMapping("/students/search/{student-name}")
    public List<Student> findStudenstByName(@PathVariable("student-name") String studentName) {

        return studentRepository.findAllByFirstNameContaining(studentName);

    }

    @DeleteMapping("/students/{student-id}")
    public void deleteStudentById(@PathVariable("student-id") Integer studentId) {

        studentRepository.deleteById(studentId);

    }

}
