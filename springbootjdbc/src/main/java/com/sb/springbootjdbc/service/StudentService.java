package com.sb.springbootjdbc.service;

import com.sb.springbootjdbc.model.Student;
import com.sb.springbootjdbc.repo.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {

    private StudentRepository repo;

    public void addStudent(Student s){
        repo.save(s);
    }
    public List<Student> getStudents(){
        return repo.findAll();
    }

    public StudentRepository getRepo() {
        return repo;
    }

    @Autowired
    public void setRepo(StudentRepository repo) {
        this.repo = repo;
    }


}