package com.lpu.SpringRest.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.lpu.SpringRest.entity.Employee;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Integer>{
	Employee findByName(String name);
	Employee findByDepartment(String department);
	Employee findByPhone(long phone);
	Employee findByEmail(String email);
	List<Employee> findBySalaryBetween(double minSal, double maxSal);
	
	
	@Query(nativeQuery = true, value="SELECT * FROM Employee ORDER BY salary DESC LIMIT 1")
	Employee getHighestSalEmployee();
	@Query(nativeQuery = true, value = "SELECT * FROM employee ORDER BY salary ASC LIMIT 1")
	Employee getLowestSalEmployee();
	
	@Query("SELECT e FROM Employee e WHERE e.department = :dept AND e.salary > :minSal")
	List<Employee> findTestingEmpWithSalConditn(@Param("dept") String department,@Param("minSal") double minSal);
	

}
 