package com.example.demo.aop;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

import com.example.demo.entity.Employee;

import java.util.Date;

@Aspect
@Component
public class EmployeeAspect {

	@Before(value = "execution(* com.example.demo.controller.EmployeeController.*(..))") //pointcut
	public void beforeAdvice(JoinPoint joinPoint) {
		
		System.out.println("Request to " + joinPoint.getSignature() + "employee started at " + new Date());
	}
	
	@After(value = "execution(* com.example.demo.controller.EmployeeController.*(..))") //pointcut
	public void afterAdvice(JoinPoint joinPoint) {
		
		System.out.println("Request to " + joinPoint.getSignature() + "employee ended at " + new Date());
	}
	
	@Before(value = "execution(* com.example.demo.service.EmployeeService.*(..))") //pointcut
	public void beforeAdviceForService(JoinPoint joinPoint) {
		
		System.out.println("Request to " + joinPoint.getSignature() + "employee started at " + new Date());
	}
	
	@After(value = "execution(* com.example.demo.service.EmployeeService.*(..))") //pointcut
	public void afterAdviceForService(JoinPoint joinPoint) {
		
		System.out.println("Request to " + joinPoint.getSignature() + "employee ended at " + new Date());
	}
	
	@AfterReturning(value = "execution(* com.example.demo.service.EmployeeService.addEmployee(..))", returning = "employee") //pointcut
	public void afterReturningAdviceForaddEmp(JoinPoint joinPoint, Employee employee) {
		
		System.out.println("Business logic to save an employee ran successfully and employee saved with id" + employee.getId());
	}
	
	@AfterThrowing(value = "execution(* com.example.demo.service.EmployeeService.addEmployee(..))", throwing = "exception") //pointcut
	public void afterthrowingAdviceForaddEmp(JoinPoint joinPoint, Exception exception) {
		
		System.out.println("Business logic to save an employee throws an exception" + exception.getMessage());
	}
	
//	@Around(value = "execution(* com.example.demo.service.EmployeeService.addEmployee(..))") //pointcut
//	public Employee aroundAdviceForaddEmp(ProceedingJoinPoint joinPoint) {		
//		System.out.println("Inside around advice in aspect: Business logic to save an employee started at" + new Date());
//		try {
//			Employee[] empArr = new Employee[1];
//			Employee dummyEmp = new Employee();
//			dummyEmp.setName("sree");
//			empArr[0] = dummyEmp;
//			Employee emp = (Employee) joinPoint.proceed(empArr);
//			return emp;
//		}catch(Throwable e) {
//			System.out.println("Inside around advice in aspect: Business logic to save an employee failed" + e.getMessage());
//		}
//		
//		System.out.println("Inside around advice in aspect: Business logic to save an employee ended at  " + new Date());
//		return null;
//	}
	
	
}
