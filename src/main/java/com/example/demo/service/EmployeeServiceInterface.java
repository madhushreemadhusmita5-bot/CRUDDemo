package com.example.demo.service;

import java.util.List;

import com.example.demo.entity.Employee;

public interface EmployeeServiceInterface {

	public Employee addEmployee(Employee employee) throws Exception;

	public List<Employee> getAllEmployee();

	public Employee getEmployeeById(Long empid);

	public void delEmployeeById(Long empid);

	public Employee getAllEmp();

//	public boolean getAllEmpBoolean();

}
