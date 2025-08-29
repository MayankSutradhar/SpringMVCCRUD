package com.ms.spmvccrud.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.ms.spmvccrud.bean.Employee;

public interface EmployeeService {
	public void saveEmployee(Employee emp);

	public void updateEmployee(Employee emp);

	public void deleteEmployee(Employee empId);

	public Employee getEmployeeById(int empId);

	public List<Employee> getAllEmployee();
}
