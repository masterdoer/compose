package com.wip.view;

import java.util.Scanner;

import com.wip.controller.EmployeeController;

public class MainClass {
	public static void main(String[] args) {

		EmployeeController ec = new EmployeeController();
		Scanner sc = new Scanner(System.in);
		String ch = null;
		do {
			System.out.println("Enter your choice:");
			System.out.println("1. Add Employee");
			System.out.println("2. View Employee");

			int choice = sc.nextInt();
			switch (choice) {
			case 1: {
				ec.addEmployee();
				break;
			}
			case 2: {
				ec.viewEmployee();
				break;
			}

			default: {
				System.out.println("Choose the right choice :");
			}

			}
			System.out.println("Do u wanna to continue? Y | y");
			ch = sc.next();
		} while (ch.equals("Y") || ch.equals("y"));
		System.out.println("Thanks for using our system :)");
		System.exit(0);
	}

}
