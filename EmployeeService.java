package com.example.ems.service;

import com.example.ems.exception.DuplicateEmployeeException;
import com.example.ems.model.Employee;
import com.example.ems.repository.EmployeeRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

@Service
public class EmployeeService {

    private static final int PAGE_SIZE = 5;
    private final EmployeeRepository repo;

    public EmployeeService(EmployeeRepository repo) { this.repo = repo; }

    public Page<Employee> list(String keyword, int page) {
        Pageable pageable = PageRequest.of(Math.max(page, 0), PAGE_SIZE, Sort.by("employeeId"));
        if (keyword == null || keyword.isBlank()) return repo.findAll(pageable);
        String k = keyword.trim();
        return repo.findByEmployeeIdContainingIgnoreCaseOrNameContainingIgnoreCase(k, k, pageable);
    }

    public long count() { return repo.count(); }

    public Employee get(String id) {
        return repo.findById(id).orElseThrow(() -> new IllegalArgumentException("Employee not found: " + id));
    }

    public void create(Employee e) {
        if (repo.existsById(e.getEmployeeId()))
            throw new DuplicateEmployeeException("employeeId", "Employee ID already exists");
        if (repo.existsByEmailIgnoreCase(e.getEmail()))
            throw new DuplicateEmployeeException("email", "Email already exists");
        repo.save(e);
    }

    public void update(Employee e) {
        if (!repo.existsById(e.getEmployeeId()))
            throw new IllegalArgumentException("Employee not found: " + e.getEmployeeId());
        boolean emailTaken = repo.findByEmailIgnoreCase(e.getEmail())
                .filter(other -> !other.getEmployeeId().equals(e.getEmployeeId())).isPresent();
        if (emailTaken) throw new DuplicateEmployeeException("email", "Email already exists");
        repo.save(e);
    }

    public void delete(String id) { repo.deleteById(id); }
}
