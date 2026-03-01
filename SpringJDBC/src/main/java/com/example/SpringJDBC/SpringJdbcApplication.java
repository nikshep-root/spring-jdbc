package com.example.SpringJDBC;

import com.example.SpringJDBC.model.Student;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import com.example.SpringJDBC.service.StudentService;

import java.util.List;

@SpringBootApplication
public class SpringJdbcApplication {

	public static void main(String[] args) {
		ApplicationContext context =  SpringApplication.run(SpringJdbcApplication.class, args);

        Student s1 = context.getBean(Student.class);
        s1.setId(104);
        s1.setName("Jhon");
        s1.setMarks(85);

        StudentService service = context.getBean(StudentService.class);
        service.addStudent(s1);

        List<Student> students = service.getStudents();
        System.out.println(students);
	}
}
