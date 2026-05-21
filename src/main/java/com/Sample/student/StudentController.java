package com.Sample.student;

import java.util.ArrayList;
import java.util.List;


import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/student")
public class StudentController {
    private List<Student> students = new ArrayList<>();
    // http://localhost:8080/students/all GET - Fetching all students.

    @GetMapping("/all")
    public List<Student> getAllStudents() {
        return students;
    }

    // http://localhost:8080/student/1

    @GetMapping("/{id}")
    public Student getStudentById(@PathVariable("id") Integer id) {
        for (Student s : students) {
            if (s.getId() == id)
                return s;
        }
        throw new RuntimeException("Student not found with id " + id);
    }

    @GetMapping()
    public List<Student> searchStudents(@RequestParam(name = "section", required = false) Character section,
            @RequestParam(name = "classStudying", required = false) Byte classStudying) {
        List<Student> filteredStudents = new ArrayList<>();
        for (Student s : students) {
            if (section != null && s.getSection() == section) {
                filteredStudents.add(s);
                continue;
            }
            if (classStudying != null && s.getClassStudying() == classStudying) {
                filteredStudents.add(s);
                continue;
            }
        }

        return filteredStudents;

    }

    @PostMapping("/add")
    public String addStudent(@RequestBody Student s) {
        students.add(s);

        return "Succesfully Added";
    }

}
