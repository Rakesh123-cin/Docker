package com.rakesh;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class StudentController {
    @Autowired
    private StudentRepo repo;
    @RequestMapping("/students")
    public List<Student> getStudents()
    {
        return repo.findAll();
    }
    @RequestMapping("/addStudent")
    public void addStudent()
    {
        Student student = new Student();
        student.setName("Rakesh Anand");
        student.setAge(24);
        repo.save(student);
    }
}
