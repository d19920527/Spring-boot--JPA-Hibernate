package com.sample.service;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.sample.model.Employee;
import com.sample.repository.EmployeeRepository;

import java.util.List;
import java.util.Optional;

@Service
public class EmployeeService {

    @Autowired
    private EmployeeRepository employeeRepository;

    // 取得所有員工
    public List<Employee> findAll() {
        return employeeRepository.findAll();
    }

    // 依據 ID 取得員工
    public Optional<Employee> findById(Long id) {
        return employeeRepository.findById(id);
    }

    // 儲存或更新員工
    public Employee save(Employee employee) {
        return employeeRepository.save(employee);
    }

    // 刪除員工
    public void deleteById(Long id) {
        employeeRepository.deleteById(id);
    }
}