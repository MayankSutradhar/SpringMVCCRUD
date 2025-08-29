package com.ms.spmvccrud.controller;

import com.ms.spmvccrud.bean.Employee;
import com.ms.spmvccrud.service.EmployeeService;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

@Controller
public class HomeController {

	@Autowired
	private EmployeeService empService;

	
	public void setEmpService(EmployeeService empService) {
		this.empService = empService;
	}

	@RequestMapping("/addEmp")
	public String getEmployeeForm(@ModelAttribute("employee") Employee employee,Model model) {
		model.addAttribute("employee", new Employee());
		return "addEmployeeForm";
	}
	
	@RequestMapping(value = "/saveEmp",method = RequestMethod.POST)
	public String saveEmployeeForm(Employee emp) {
		if(emp.getEmpId()==0) {
			empService.saveEmployee(emp);
		}else {
			empService.updateEmployee(emp);
		}
		
		return "redirect:/viewEmp";
	}
	
	@RequestMapping(value = "/empEdit/{empId}",method = RequestMethod.GET)
	public String getEmployeeById(@PathVariable int empId,Model model) {
		Employee emp = empService.getEmployeeById(empId);
		System.out.println("Emp:"+emp);
		model.addAttribute("employee", emp);
		return "addEmployeeForm";
	}
	
	@RequestMapping(value = "/empDelete/{empId}",method = RequestMethod.GET)
	public String deleteEmployee(@PathVariable int empId) {
		Employee emp = empService.getEmployeeById(empId);
		empService.deleteEmployee(emp);
		return "redirect:/viewEmp";
	}
	
	@RequestMapping("/viewEmp")
	public String getViewEmployeeDetails(Model model) {
		List<Employee> empList=empService.getAllEmployee();
		model.addAttribute("empList", empList);
		return "viewEmployeeDetails";
	}
}
