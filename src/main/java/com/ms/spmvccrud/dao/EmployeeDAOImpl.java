package com.ms.spmvccrud.dao;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.orm.hibernate4.HibernateTemplate;
import org.springframework.stereotype.Repository;
import com.ms.spmvccrud.bean.Employee;

@Repository("empDao")
public class EmployeeDAOImpl implements EmployeeDAO {

	@Autowired
	private HibernateTemplate hibTemplate;
	
	public void setHibTemplate(HibernateTemplate hibTemplate) {
		this.hibTemplate = hibTemplate;
	}

	
	public void saveEmployee(Employee emp) {
		hibTemplate.save(emp);
	}

	public void updateEmployee(Employee emp) {
		hibTemplate.update(emp);
	}

	public void deleteEmployee(Employee empId) {
		hibTemplate.delete(empId);
	}

	public Employee getEmployeeById(int empId) {
		Employee emp=hibTemplate.get(Employee.class, empId);
		return emp;
	}

	public List<Employee> getAllEmployee() {
		List<Employee> empList=new ArrayList<Employee>();
		empList=hibTemplate.loadAll(Employee.class);
		return empList;
	}



}
