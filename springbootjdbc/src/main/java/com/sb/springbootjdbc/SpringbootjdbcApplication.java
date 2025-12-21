package com.sb.springbootjdbc;

import com.sb.springbootjdbc.model.Student;
import com.sb.springbootjdbc.service.StudentService;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

import java.util.List;

@SpringBootApplication
public class SpringbootjdbcApplication {

	public static void main(String[] args) {
		ApplicationContext context = SpringApplication.run(SpringbootjdbcApplication.class, args);

        Student s1 = context.getBean(Student.class);
        s1.setName("Navin");
        s1.setRollNo(104);
        s1.setMarks(78);

        StudentService service =  context.getBean(StudentService.class);
        service.addStudent(s1);

        List<Student> students = service.getStudents();
        System.out.println(students);

	}
}
