package com.example.studentapi.controller;

import com.example.studentapi.model.Student;
import com.example.studentapi.service.StudentService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/students")
@CrossOrigin(origins = "*")
public class StudentController {
    private final StudentService service;
    public StudentController(StudentService service){
        this.service=service;

    }
    @GetMapping
    public List<Student> getAll(){
            return service.getAllStudents();
    }
    @GetMapping("/{id}")
    public ResponseEntity<Student> getById(@PathVariable Long id){
        return service.getStudentById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());

    }
    @PostMapping
    public Student create(@RequestBody Student student){
        return service.saveStudent(student);
    }
    @PutMapping("/{id}")
    public ResponseEntity<Student> update(@PathVariable Long id, @RequestBody Student student){
        return service.getStudentById(id)
                .map(existingStudent ->{
                    Student updated = service.updateStudent(student,id);
                    return ResponseEntity.ok(updated);
                })
                .orElse(ResponseEntity.notFound().build());

    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id){
        service.deleteStudent(id);
    }

}
