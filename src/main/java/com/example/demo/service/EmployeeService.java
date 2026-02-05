package com.example.demo.service;

import java.util.List;
import java.util.stream.Collector;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.custom.exception.BusinessException;
import com.example.demo.custom.exception.EmptyInputException;
import com.example.demo.entity.Employee;
import com.example.demo.repository.EmployeeRepo;

@Service
public class EmployeeService implements EmployeeServiceInterface{

	@Autowired
	private EmployeeRepo empRepo;

	@Override
	public Employee addEmployee(Employee employee) {
		
		if (employee.getName().isEmpty() || employee.getName().length() == 0){
			throw new EmptyInputException("601","Please send proper name, its blank.");
		}
		try {
			Employee savedEmployee = empRepo.save(employee);
			return savedEmployee;
		}catch(IllegalArgumentException e) {
			throw new BusinessException("602", "Given employee is null" + e.getMessage());
		}catch(Exception e) {
			throw new BusinessException("603", "Something went wrong in Service layer while saving employees" + e.getMessage());
		}
	}
	
//	@Override
//	public Employee addEmployee(Employee employee) throws Exception{
////		if(employee.getName().length() > 5)
////			throw new Exception("Please reduce the size");
//		
//		Employee savedEmployee = empRepo.save(employee);
//		return savedEmployee;
//		
//	}

	@Override
	public List<Employee> getAllEmployee() {
		List<Employee> empList = null;
		try {
				empList = empRepo.findAll().stream().collect(Collectors.toList());
		}catch(Exception e) {
			throw new BusinessException("605", "Something went wrong in Service layer while fetching all employees" + e.getMessage());
		}
		if(empList.isEmpty())
			throw new BusinessException("604", "Returned list is empty.");
		return empList;
		
	}
	
	@Override
	public Employee getAllEmp() {
		Employee emps = empRepo.findAll().stream().parallel().filter(emp -> emp.getName().contains("Madh")).findAny().get();
		return emps;
		
	}
	
//	@Override
//	public Boolean getAllEmpBoolean() {
//		Boolean emps = empRepo.findAll().stream().noneMatch(emp -> emp.getName().contains("Madh1"));
//		return emps;
//		
//	}

	@Override
	public Employee getEmployeeById(Long empid) {
//		try {
			return empRepo.findById(empid).get();
//		}catch(IllegalArgumentException e) {
//			throw new BusinessException("606", "Given employee  id is null, please send some id to be searched." + e.getMessage());
//		}catch(Exception e) {
//			throw new BusinessException("607", "Given employee id is not exists in DB." + e.getMessage());
//		}
		
		
	}

	@Override
	public void delEmployeeById(Long empid) {
		try {
			empRepo.deleteById(empid);
		}catch(IllegalArgumentException e) {
			throw new BusinessException("608", "Given employee  id is null, please send some id to be searched." + e.getMessage());
		}
	}
}
