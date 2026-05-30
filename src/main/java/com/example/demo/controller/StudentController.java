package com.example.demo.controller;

import com.example.demo.entity.Student;
import com.example.demo.service_1.StudentService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;

import org.springframework.ui.Model;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.List;

@Controller
public class StudentController {

    @Autowired
    private StudentService studentService;

    @GetMapping("/students")
    public String listStudents(Model model) {

        List<Student> students =
                studentService.getAllStudents();

        double totalMarks = 0;
        double totalAttendance = 0;

        for(Student s : students){

            totalMarks += s.getMarks();
            totalAttendance += s.getAttendance();
        }

        double avgMarks = 0;
        double avgAttendance = 0;

        if(!students.isEmpty()){

            avgMarks =
                    totalMarks / students.size();

            avgAttendance =
                    totalAttendance / students.size();
        }

        model.addAttribute("students", students);
        model.addAttribute("avgMarks", avgMarks);
        model.addAttribute("avgAttendance", avgAttendance);

        return "students";
    }

    @GetMapping("/students/new")
    public String createStudentForm(Model model){

        Student student = new Student();

        model.addAttribute("student", student);

        return "create_student";
    }

    @PostMapping("/students")
    public String saveStudent(@ModelAttribute("student") Student student){

        studentService.saveStudent(student);

        return "redirect:/students";
    }

    @GetMapping("/courses")
    public String coursesPage(Model model){

        model.addAttribute("totalCourses", 5);

        return "courses";
    }

    @GetMapping("/attendance")
    public String attendancePage(Model model){

        List<Student> students =
                studentService.getAllStudents();

        double totalAttendance = 0;

        for(Student s : students){

            totalAttendance += s.getAttendance();
        }

        double avgAttendance = 0;

        if(!students.isEmpty()){

            avgAttendance =
                    totalAttendance / students.size();
        }

        model.addAttribute("students", students);
        model.addAttribute("avgAttendance", avgAttendance);

        return "attendance";
    }

    @GetMapping("/settings")
    public String settingsPage(){

        return "settings";
    }
}