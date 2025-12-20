package com.sb.springbootjdbc.repo;

import com.sb.springbootjdbc.model.Student;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;


@Repository
public class StudentRepository {
    public void save(Student s){
        System.out.println("saved in db");
    }

    public List<Student> findAll(){
        List<Student> students = new ArrayList<>();
        return students;

    }
}