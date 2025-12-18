package com.example.demoWebJPAEx.Controller;

import com.example.demoWebJPAEx.Model.Student;
import com.example.demoWebJPAEx.Service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/student")
public class StudentController {

    @Autowired
    private StudentService stds;

    @GetMapping("/getstd")
    public List<Student> getStudents(){
        return stds.getStudents();
    }

    @PostMapping("/addstd")
    public Student addStudent(@RequestBody Student s){
        return stds.addStudent(s);
    }

    @PutMapping("/update/{id}")
    public Student updateStudent(@PathVariable Long id,@RequestBody Student std){
        return stds.updateStudent(id,std);
    }

    @DeleteMapping("/dlt/{id}")
    public String deleteStudent(@PathVariable Long id){
        return stds.deleteStudent(id);
    }

}
