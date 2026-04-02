package com.lpu.SpringRest.service;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.stereotype.Service;

import com.lpu.SpringRest.Repository.EmployeeRepository;
import com.lpu.SpringRest.entity.Employee;

@Service
public class EmployeeService {
	@Autowired
	private EmployeeRepository repository;

	public Employee saveEmployee(Employee employee) {
		return repository.save(employee);
	}

	public List<Employee> fetchAll() {
		return repository.findAll();
	}

	public Employee getById(int id) {
		return repository.findById(id).orElse(null);
	}

	public void deleteEmployeeById(int id) {
		repository.deleteById(id);
	}

	public Employee findEmployeeByName(String name) {
		return repository.findByName(name);
	}

	public Employee findEmployeeByPhone(long phone) {
		return repository.findByPhone(phone);
	}

	public Employee findEmployeeByEmail(String email) {
		return repository.findByEmail(email);
	}

	public Employee findEmployeeByDepartment(String department) {
		return repository.findByDepartment(department);

	}
	public List<Employee> salRange(double minSal,Double maxSal){
		return repository.findBySalaryBetween(minSal, maxSal);
	}
	public Employee highestSal() {
		return repository.getHighestSalEmployee();
	}
	public Employee lowestSal() {
		return repository.getLowestSalEmployee();
	}
	public List<Employee> findTesting(String department, double minSal){
		return repository.findTestingEmpWithSalConditn(department, minSal);
	}

	public Employee updateEmployee(int id, Employee employee) {
		// TODO Auto-generated method stub
		Employee emp=repository.findById(id).get();
		emp.setName(employee.getName());
		emp.setDepartment(employee.getDepartment());
		emp.setEmail(employee.getEmail());
		emp.setPhone(employee.getPhone());
		emp.setSalary(employee.getSalary());
		return repository.save(emp);
	}
	
}
