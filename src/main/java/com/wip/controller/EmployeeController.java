package com.wip.controller;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Scanner;

import com.wip.dao.EmployeeDao;
import com.wip.dao.EmployeeDaoImpl;
import com.wip.model.Employee;

public class EmployeeController  {
	Employee employee;
	
	Scanner sc = new Scanner(System.in);
	
	EmployeeDao dao = new EmployeeDaoImpl();
	public void addEmployee() {
		employee = new Employee();
		System.out.println("Enter empno:");
		int eno = sc.nextInt();
		employee.setEmpno(eno);

		System.out.println("Enter Ename");
		String ename = sc.next();
		employee.setEname(ename);
		
		
		dao.createEmployee(employee);
		System.out.println("Employee added Successfully !!!!");
	}

	public void viewEmployee() {
	
		dao.viewEmployee();
	}

}
