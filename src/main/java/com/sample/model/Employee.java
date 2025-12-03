package com.sample.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity // 標記這個類別是一個 JPA 實體
public class Employee {

    @Id // 標記為主鍵
    @GeneratedValue(strategy = GenerationType.IDENTITY) // 設定主鍵自動生成策略
    private Long id;

    private String firstName;
    private String lastName;
    private String email;

    // --- 構造函數 (Constructors) ---

    public Employee() {
    }

    public Employee(String firstName, String lastName, String email) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
    }

    // --- Getter and Setter (省略其他 Setter/Getter 以簡化) ---

    public Long getId() {
        return id;
    }

    public String getLastName() {
		return lastName;
	}

	public void setLastName(String lastName) {
		this.lastName = lastName;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}

	public String getFirstName() {
        return firstName;
    }
    
    // ... 其他 Getter/Setter ...

    @Override
    public String toString() {
        return "Employee [id=" + id + ", firstName=" + firstName + ", lastName=" + lastName + "]";
    }
}