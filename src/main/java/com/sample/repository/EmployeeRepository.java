package com.sample.repository;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.sample.model.Employee;


// JpaRepository<T, ID>：T是實體類別，ID是主鍵型別
@Repository 
public interface EmployeeRepository extends JpaRepository<Employee, Long> {

    // Spring Data JPA 允許您透過方法名稱定義自定義查詢，例如：
    // List<Employee> findByLastName(String lastName);
}