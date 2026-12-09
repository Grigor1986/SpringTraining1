package com.example.mvc.controller;

import com.example.mvc.dto.EmployeeDto;
import com.example.mvc.dto.SaveEmployeeDto;
import com.example.mvc.model.Employee;
import com.example.mvc.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import javax.validation.Valid;
import java.util.List;

@Controller
public class EmployeeController {

    @Autowired
    private EmployeeService employeeService;

    @GetMapping("/")
    public String getMainPage(Model model) {
        List<EmployeeDto> employees = employeeService.finAll();
        model.addAttribute("employees", employees);
        return "main-page-employee";
    }

    @GetMapping("/add")
    public String getAddPage(Model model) {
        model.addAttribute("saveEmployeeDto", new SaveEmployeeDto());
        return "add-employee";
    }

    @PostMapping("/save")
    public String saveEmployee(@Valid @ModelAttribute SaveEmployeeDto saveEmployeeDto, BindingResult bindingResult) {
        if (bindingResult.hasErrors()) {
            return "add-employee";
        }
        employeeService.save(saveEmployeeDto);
        return "/redirect:/";
    }

    @GetMapping("/delete")
    public String deleteEmployee(@RequestParam Integer id) {
        employeeService.delete(id);
        return "redirect:/";
    }

    @GetMapping("/update")
    public String updateEmployee(@RequestParam Integer id, Model model) {
        SaveEmployeeDto saveEmployee = employeeService.getById(id);
        return "add-employee";
    }
}
