package com.example.ems.controller;

import com.example.ems.exception.DuplicateEmployeeException;
import com.example.ems.model.Employee;
import com.example.ems.service.EmployeeService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class EmployeeController {

    private final EmployeeService service;

    public EmployeeController(EmployeeService service) { this.service = service; }

    @GetMapping({"/dashboard", "/employees"})
    public String dashboard(@RequestParam(defaultValue = "") String keyword,
                            @RequestParam(defaultValue = "0") int page, Model model) {
        Page<Employee> result = service.list(keyword, page);
        model.addAttribute("page", result);
        model.addAttribute("employees", result.getContent());
        model.addAttribute("keyword", keyword);
        model.addAttribute("total", service.count());
        return "dashboard";
    }

    @GetMapping("/employees/new")
    public String newForm(Model model) {
        model.addAttribute("employee", new Employee());
        model.addAttribute("editMode", false);
        return "employee-form";
    }

    @PostMapping("/employees")
    public String create(@Valid @ModelAttribute("employee") Employee employee, BindingResult result,
                         Model model, RedirectAttributes ra) {
        if (!result.hasErrors()) {
            try {
                service.create(employee);
                ra.addFlashAttribute("success", "Employee added successfully.");
                return "redirect:/dashboard";
            } catch (DuplicateEmployeeException ex) {
                result.rejectValue(ex.getField(), "duplicate", ex.getMessage());
            }
        }
        model.addAttribute("editMode", false);
        return "employee-form";
    }

    @GetMapping("/employees/edit/{id}")
    public String editForm(@PathVariable String id, Model model, RedirectAttributes ra) {
        try {
            model.addAttribute("employee", service.get(id));
        } catch (IllegalArgumentException ex) {
            ra.addFlashAttribute("error", ex.getMessage());
            return "redirect:/dashboard";
        }
        model.addAttribute("editMode", true);
        return "employee-form";
    }

    @PostMapping("/employees/update")
    public String update(@Valid @ModelAttribute("employee") Employee employee, BindingResult result,
                         Model model, RedirectAttributes ra) {
        if (!result.hasErrors()) {
            try {
                service.update(employee);
                ra.addFlashAttribute("success", "Employee updated successfully.");
                return "redirect:/dashboard";
            } catch (DuplicateEmployeeException ex) {
                result.rejectValue(ex.getField(), "duplicate", ex.getMessage());
            } catch (IllegalArgumentException ex) {
                ra.addFlashAttribute("error", ex.getMessage());
                return "redirect:/dashboard";
            }
        }
        model.addAttribute("editMode", true);
        return "employee-form";
    }

    @PostMapping("/employees/delete/{id}")
    public String delete(@PathVariable String id, RedirectAttributes ra) {
        service.delete(id);
        ra.addFlashAttribute("success", "Employee deleted successfully.");
        return "redirect:/dashboard";
    }
}
