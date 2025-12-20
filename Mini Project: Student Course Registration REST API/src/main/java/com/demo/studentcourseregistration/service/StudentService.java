package com.demo.studentcourseregistration.service;

import com.demo.studentcourseregistration.model.Student;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class StudentService {

    private final List<Student>students = new ArrayList<>();

    public List<Student> getAllStudents(){
        return students;
    }

    public Student getStudent(int id){
        return students.stream()
                .filter(s->s.getId() == id)
                .findFirst()
                .orElse(null);
    }

    public Student addStudent(Student student){
        students.add(student);
        return student;
    }

    public boolean deleteStudent(int id){
        return students.removeIf(e->e.getId() == id);
    }
}
