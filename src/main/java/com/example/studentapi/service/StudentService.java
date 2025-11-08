package com.example.studentapi.service;

import com.example.studentapi.model.Student;
import com.example.studentapi.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class StudentService {
    private final StudentRepository respository;
    public StudentService(StudentRepository respository){
        this.respository =respository;

    }
    public List<Student> getAllStudents(){
        return respository.findAll();
    }
    public Optional<Student> getStudentById(Long id){
        return respository.findById(id);
    }
    public Student saveStudent(Student student){
        return respository.save(student);
    }
    public Student updateStudent(Student student, Long id){
        student.setId(id);
        return respository.save(student);
    }
    public void deleteStudent(Long id){
        respository.deleteById(id);
    }
}
