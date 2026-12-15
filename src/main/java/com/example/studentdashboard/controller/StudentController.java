package com.example.studentdashboard.controller;

import com.example.studentdashboard.model.Student;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicLong;

@Controller
public class StudentController {
    private final List<Student> students = new CopyOnWriteArrayList<>();
    private final AtomicLong nextId = new AtomicLong(4);

    public StudentController() {
        students.add(new Student(1, "Aarav Mehta", "aarav@example.com", "Computer Science"));
        students.add(new Student(2, "Diya Sharma", "diya@example.com", "Information Technology"));
        students.add(new Student(3, "Kabir Rao", "kabir@example.com", "Data Science"));
    }

    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("students", students);
        model.addAttribute("studentCount", students.size());
        return "index";
    }

    @PostMapping("/students")
    public String addStudent(@RequestParam String name,
                             @RequestParam String email,
                             @RequestParam String course,
                             RedirectAttributes redirectAttributes) {
        String cleanName = name.trim();
        String cleanEmail = email.trim();
        String cleanCourse = course.trim();

        if (cleanName.isEmpty() || cleanEmail.isEmpty() || cleanCourse.isEmpty()) {
            redirectAttributes.addFlashAttribute("error", "Please complete all three fields.");
            return "redirect:/";
        }

        students.add(new Student(nextId.getAndIncrement(), cleanName, cleanEmail, cleanCourse));
        redirectAttributes.addFlashAttribute("success", "Student added successfully.");
        return "redirect:/";
    }

    @PostMapping("/students/delete")
    public String deleteStudent(@RequestParam long id, RedirectAttributes redirectAttributes) {
        boolean removed = students.removeIf(student -> student.getId() == id);
        redirectAttributes.addFlashAttribute(
                removed ? "success" : "error",
                removed ? "Student removed." : "Student could not be found."
        );
        return "redirect:/";
    }
}
