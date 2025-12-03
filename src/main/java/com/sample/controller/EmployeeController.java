package com.sample.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.sample.model.Employee;
import com.sample.service.EmployeeService;

import java.util.List;

@RestController // 標記為 RESTful 控制器
@RequestMapping("/employees") // 定義基礎 URL 路徑
//網址--->http://localhost/api/employees
public class EmployeeController {
//	@RequestMapping("/")
//	String hello() {
//		return "Web API 已啟用";
//	}
    @Autowired
    private EmployeeService employeeService;

  
    
    // GET /api/employees - 取得所有員工
    @GetMapping
    public List<Employee> getAllEmployees() {
        return employeeService.findAll();
    }

    // GET /api/employees/{id} - 依據 ID 取得單一員工
    @GetMapping("/{id}")
    public ResponseEntity<Employee> getEmployeeById(@PathVariable Long id) {
        return employeeService.findById(id)
                .map(ResponseEntity::ok) // 找到則返回 200 OK 和員工資料
                .orElse(ResponseEntity.notFound().build()); // 找不到則返回 404 Not Found
    }

    // POST /api/employees - 建立新員工
    @PostMapping
    public Employee createEmployee(@RequestBody Employee employee) {
        return employeeService.save(employee);
    }

    // PUT /api/employees/{id} - 更新員工資料
    @PutMapping("/{id}")
    public ResponseEntity<Employee> updateEmployee(@PathVariable Long id, @RequestBody Employee employeeDetails) {
        return employeeService.findById(id)
                .map(employee -> {
                    employee.setFirstName(employeeDetails.getFirstName());
                    employee.setLastName(employeeDetails.getLastName());
                    employee.setEmail(employeeDetails.getEmail());
                    Employee updatedEmployee = employeeService.save(employee);
                    return ResponseEntity.ok(updatedEmployee);
                })
                .orElse(ResponseEntity.notFound().build());
    }

    // DELETE /api/employees/{id} - 刪除員工
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteEmployee(@PathVariable Long id) {
        return employeeService.findById(id)
                .map(employee -> {
                    employeeService.deleteById(id);
                    return ResponseEntity.ok().build(); // 返回 200 OK (無內容)
                })
                .orElse(ResponseEntity.notFound().build());
    }
}