package com.school.controller;

import com.school.entity.SchoolClass;
import com.school.repository.SchoolClassRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class SchoolClassController {

    private final SchoolClassRepository classRepository;

    public SchoolClassController(SchoolClassRepository classRepository) {
        this.classRepository = classRepository;
    }

    @GetMapping("/classes")
    public String viewClasses(Model model) {
        model.addAttribute("classes", classRepository.findAll());
        return "classes";
    }

    @GetMapping("/classes/add")
    public String addClassForm(Model model) {
        model.addAttribute("schoolClass", new SchoolClass());
        return "add-class";
    }

    @PostMapping("/classes/save")
    public String saveClass(@ModelAttribute SchoolClass schoolClass) {
        classRepository.save(schoolClass);
        return "redirect:/classes";
    }

    @GetMapping("/classes/edit/{id}")
    public String editClass(@PathVariable Long id, Model model) {
        SchoolClass schoolClass = classRepository.findById(id).orElseThrow();
        model.addAttribute("schoolClass", schoolClass);
        return "edit-class";
    }

    @PostMapping("/classes/update")
    public String updateClass(@ModelAttribute SchoolClass schoolClass) {
        classRepository.save(schoolClass);
        return "redirect:/classes";
    }

    @GetMapping("/classes/delete/{id}")
    public String deleteClass(@PathVariable Long id) {
        classRepository.deleteById(id);
        return "redirect:/classes";
    }
}
