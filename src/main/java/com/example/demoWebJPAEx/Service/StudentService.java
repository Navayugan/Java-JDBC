package com.example.demoWebJPAEx.Service;

import com.example.demoWebJPAEx.Model.Student;
import com.example.demoWebJPAEx.Repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class StudentService {
    @Autowired
    private StudentRepository stdrep;

    public List<Student> getStudents() {
        return stdrep.findAll();
    }

    public Student addStudent(Student s) {
        return stdrep.save(s);
    }

    public Student updateStudent(Long id, Student std) {
        Optional<Student> s = stdrep.findById(id);

        if (s.isPresent()){
            Student student = s.get();
            student.setName(std.getName());
            student.setAge(std.getAge());
            student.setCourse(std.getCourse());
            student.setYear(std.getYear());
            return stdrep.save(student);
        }
        return null;
    }

    public String deleteStudent(Long id) {
        stdrep.deleteById(id);
        return "deleted successfully";
    }

}
