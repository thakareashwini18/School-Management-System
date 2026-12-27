package com.school.controller;

import com.school.entity.Student;
import com.school.repository.StudentRepository;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@Controller
public class HomeController {

    private final StudentRepository studentRepository;

    public HomeController(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    @GetMapping("/")
    public String home(Model model) {

        List<Student> allStudents = studentRepository.findAll();

        long totalStudents = allStudents.size();

        long totalClasses = allStudents.stream()
                .map(Student::getStudentClass)
                .filter(c -> c != null && !c.trim().isEmpty())
                .distinct()
                .count();

        List<Student> recentStudents = studentRepository.findAll(
                Sort.by(Sort.Direction.DESC, "id")
        ).stream().limit(5).toList();

        model.addAttribute("totalStudents", totalStudents);
        model.addAttribute("totalClasses", totalClasses);
        model.addAttribute("recentStudents", recentStudents);

        return "home";
    }
}
