package com.ms.spmvccrud.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.ms.spmvccrud.bean.Employee;
import com.ms.spmvccrud.dao.EmployeeDAO;

@Service("empService")
@Transactional
public class EmployeeServiceImpl implements EmployeeService{

	@Autowired
	private EmployeeDAO empDao;
	
	

	@Transactional
	public void saveEmployee(Employee emp) {
		empDao.saveEmployee(emp);
	}

	@Transactional
	public void updateEmployee(Employee emp) {
		// TODO Auto-generated method stub
		empDao.updateEmployee(emp);
	}

	@Transactional
	public void deleteEmployee(Employee empId) {
		empDao.deleteEmployee(empId);
	}

	public Employee getEmployeeById(int empId) {
		return empDao.getEmployeeById(empId);
	}

	public List<Employee> getAllEmployee() {
		List<Employee> empList=empDao.getAllEmployee();
		return empList;
	}
	


}
