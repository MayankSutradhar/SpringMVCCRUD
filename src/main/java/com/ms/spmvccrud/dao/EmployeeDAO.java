package com.ms.spmvccrud.dao;

import java.util.List;

import org.springframework.stereotype.Repository;

import com.ms.spmvccrud.bean.Employee;

public interface EmployeeDAO {
	public void saveEmployee(Employee emp);

	public void updateEmployee(Employee emp);

	public void deleteEmployee(Employee empId);

	public Employee getEmployeeById(int empId);

	public List<Employee> getAllEmployee();
}
