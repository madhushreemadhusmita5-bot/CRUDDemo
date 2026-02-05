package com.example.demo.controller;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.function.Function;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.custom.exception.BusinessException;
import com.example.demo.custom.exception.ControllerException;
import com.example.demo.entity.Employee;
import com.example.demo.repository.EmployeeRepo;
import com.example.demo.service.EmployeeServiceInterface;

@RestController
@RequestMapping("/code")
public class EmployeeController {
	
	@Autowired
	private EmployeeServiceInterface employeeServiceInterface;
	
	@Autowired
	private EmployeeRepo emprepo;
	
	@GetMapping("/home")
	public String Home() {
		
		return "Hello World!!";
	}
	
	
	@PostMapping("/save")
	public ResponseEntity<?> addEmployee(@RequestBody Employee employee){
		try {
			Employee empsaved = employeeServiceInterface.addEmployee(employee);
			return new ResponseEntity<Employee>(empsaved, HttpStatus.CREATED);
		}catch(BusinessException e) {
			ControllerException ce = new ControllerException(e.getErrorCode(), e.getErrorMessage());
			return new ResponseEntity<ControllerException>(ce, HttpStatus.BAD_REQUEST);
		}catch(Exception e) {
			ControllerException ce = new ControllerException("611","Something went wrong in controller while saving employee details.");
			return new ResponseEntity<ControllerException>(ce, HttpStatus.BAD_REQUEST);
		}
	}
	
	@GetMapping("/emp/{empid}")
	public ResponseEntity<?> getEmployeeById(@PathVariable ("empid") Long empid){
		try {
			Employee empDetail = employeeServiceInterface.getEmployeeById(empid);
			System.out.println(empDetail);
			
			return new ResponseEntity<Employee>(empDetail, HttpStatus.OK);
		}catch(BusinessException e) {
			ControllerException ce = new ControllerException(e.getErrorCode(), e.getErrorMessage());
			return new ResponseEntity<ControllerException>(ce, HttpStatus.BAD_REQUEST);
		}catch(Exception e) {
			ControllerException ce = new ControllerException("612","Something went wrong in controller while getting employee details by id.");
			return new ResponseEntity<ControllerException>(ce, HttpStatus.BAD_REQUEST);
		}
	}
	
//	@GetMapping("/emp/{empid}")
//	public ResponseEntity<Employee> getEmployeeById(@PathVariable ("empid") Long empid){
//			Employee empDetail = employeeServiceInterface.getEmployeeById(empid);
//			System.out.println(empDetail);
//			
//			return new ResponseEntity<Employee>(empDetail, HttpStatus.OK);
//	}
	@GetMapping("/all")
	public ResponseEntity<List<?>> getAllEmployee(){
		List<ControllerException> lce = new ArrayList<ControllerException>();
		try {
			List<Employee> empDetails = employeeServiceInterface.getAllEmployee();			
			return new ResponseEntity<List<?>>(empDetails, HttpStatus.OK);
		}catch(BusinessException e) {
			ControllerException ce = new ControllerException(e.getErrorCode(), e.getErrorMessage());
			lce.add(ce);
			return new ResponseEntity<List<?>>(lce, HttpStatus.BAD_REQUEST);
		}catch(Exception e) {
			ControllerException ce = new ControllerException("611","Something went wrong in controller while saving employee details.");
			lce.add(ce);
			return new ResponseEntity<List<?>>(lce, HttpStatus.BAD_REQUEST);
		}
	}
	
	@GetMapping("/findall")
	public ResponseEntity<?> getAllEmp(){
		Employee empDetails = employeeServiceInterface.getAllEmp();			
		return new ResponseEntity<>(empDetails, HttpStatus.OK);
		
	}
	
	@GetMapping("/findallemp")
	public ResponseEntity<?> getAllEmployeec(){
		List<String> empDetails = emprepo.findAll().stream().map(emp -> emp.getName()).sorted().collect(Collectors.toList());
		String names =  empDetails.stream().map(name -> name.toUpperCase()).collect(Collectors.joining(",  "));
		
//		Set<String> duplicateName = empDetails.stream().filter(name -> Collections.frequency(empDetails, name) > 1).collect(Collectors.toSet());
//		Map<String, Long> duplicatenames = empDetails.stream().collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
//		Set<String> duplicatename = duplicatenames.entrySet().stream().filter(entry -> entry.getValue() > 1).map(entry -> entry.getKey()).collect(Collectors.toSet());
//		Set<String> uniqueNames = new HashSet<>();
//		Set<String> duplicateNames = empDetails.stream().filter(name -> !uniqueNames.add(name)).collect(Collectors.toSet());
		return new ResponseEntity<>(names, HttpStatus.OK);
		
	}
	
	@GetMapping("/employee/{empid}")
	public ResponseEntity<?> getEmpById(@PathVariable ("empid") Long empid){
			Optional<Employee> empDetail = emprepo.findById(empid);
			System.out.println(empDetail);
			if(!empDetail.isEmpty()) {
				Optional<String> name = Optional.ofNullable(empDetail.get().getName());
//				String names = Optional.ofNullable(empDetail.get().getName()).orElse("Annonymous");
//				String namesget = Optional.ofNullable(empDetail.get().getName()).orElseGet(() -> "Annonymous");
				String namesex = Optional.ofNullable(empDetail.get().getName()).orElseThrow(() -> new IllegalArgumentException("The id you pass is not associated with db"));
				return new ResponseEntity<>(namesex, HttpStatus.OK);
			}else
			
				return new ResponseEntity<>("Sorry emp id with given id is not present", HttpStatus.OK);
	}
	
	
//	@GetMapping("/findallbool")
//	public ResponseEntity<?> getAllEmpboolean(){
//		boolean empDetails = employeeServiceInterface.getAllEmpBoolean();			
//		return new ResponseEntity<>(empDetails,HttpStatus.ACCEPTED);
//		
//	}
	
	@PutMapping("/update")
	public ResponseEntity<?> updateEmployee(@RequestBody Employee employee){
		try {
			Employee empsaved = employeeServiceInterface.addEmployee(employee);
			return new ResponseEntity<Employee>(empsaved, HttpStatus.CREATED);
		}catch(BusinessException e) {
			ControllerException ce = new ControllerException(e.getErrorCode(), e.getErrorMessage());
			return new ResponseEntity<ControllerException>(ce, HttpStatus.BAD_REQUEST);
		}catch(Exception e) {
			ControllerException ce = new ControllerException("613","Something went wrong in controller while updating employee details.");
			return new ResponseEntity<ControllerException>(ce, HttpStatus.BAD_REQUEST);
		}
	}
	
	@DeleteMapping("/delete/{empid}")
	public ResponseEntity<Void> delEmployeeById(@PathVariable ("empid") Long empid){
		employeeServiceInterface.delEmployeeById(empid);
		return new ResponseEntity<Void>(HttpStatus.ACCEPTED);
	} 

}
