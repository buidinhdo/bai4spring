package com.example.bai4spring.controller;

import com.example.bai4spring.model.Employee;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@Controller
public class EmployeeController {

    @GetMapping("/employees")
    public String showEmployees(Model model) {

        List<Employee> employees = List.of(
                new Employee(1, "Nguyen Van A", 900),
                new Employee(2, "Tran Thi B", 1200),
                new Employee(3, "Le Van C", 1500),
                new Employee(4, "Pham Thi D", 800),
                new Employee(5, "Hoang Van E", 2000)
        );

        model.addAttribute("employees", employees);

        return "list-employees";
    }
}
