package com.lpu.SpringRest.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.lpu.SpringRest.entity.Employee;
import com.lpu.SpringRest.service.EmployeeService;
@RequestMapping("/employee")
@RestController
public class EmployeeController {
	@Autowired
	private EmployeeService service;
	@GetMapping("/all")
	public List<Employee> findall(){
		return service.fetchAll();
	}
	@GetMapping("/id/{id}")
	public Employee findById(@PathVariable int id) {
		return service.getById(id);
	}
	@GetMapping("/name/{name}")
	public Employee findByName(@PathVariable String name) {
		return service.findEmployeeByName(name);
	}
	@GetMapping("/phone/{phone}")
	public Employee findByPhone(@PathVariable long phone) {
		return service.findEmployeeByPhone(phone);
	}
	@GetMapping("/email/{email}")
	public Employee findByEmail(@PathVariable String email) {
		return service.findEmployeeByEmail(email);
	}
	@GetMapping("/department/{department}")
	public Employee findByDept(@PathVariable String department) {
		return service.findEmployeeByDepartment(department);
	}
	@PostMapping("/save")
	public Employee save(@RequestBody Employee employee) {
		return service.saveEmployee(employee);
	}
	@DeleteMapping("/delete/{id}")
	public String deleteByID(@PathVariable int id) {
		service.deleteEmployeeById(id);
		return "Employee deleted";
	}
	@PutMapping("/update/{id}")
	public Employee update(@PathVariable int id,@RequestBody Employee newData) {
		return service.updateEmployee(id, newData);
	}
	@GetMapping("/salRange")
	public List<Employee> salRangeEmp(@RequestParam double minSal, double maxSal){
		return service.salRange(minSal, maxSal);
	}
	@GetMapping("/lowestSal")
	public Employee lowest() {
		return service.lowestSal();
	}
	@GetMapping("/highestSal")
	public Employee highestSal() {
		return service.highestSal();
	}
	@GetMapping("/testing")
	public List<Employee> testing(@RequestParam String department, @RequestParam double minSal){
		return service.findTesting(department, minSal);
	}
	
	
}
