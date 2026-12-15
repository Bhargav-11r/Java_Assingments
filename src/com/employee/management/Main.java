package com.employee.management;
//Controller

import java.util.Scanner;

public class Main {
//Creating object of the service module class i.e EmployeeService to access the methods
	EmployeeService service = new EmployeeService();

	Scanner sc = new Scanner(System.in);

	public static void main(String[] args) {

		Main main = new Main();
		main.menu();

	}
//Method to displays the menu and take input from the user
	public void menu() {
		int ch;
		do {
			System.out.println("\nWelcome to the Employee Management System !");
			System.out.println("\nPlease select from the follwing :");
			System.out.println(
//Menu to display
					"\n1.Add Employee\n2.View All Employee\n3.Search Employee By ID\n4.Update Employee\n5.Delete EMployee\n6.Exit System");
//Taking user input
			System.out.println("\nEnter you choice :");
			ch = sc.nextInt();

			switch (ch) {

			case 1:
				service.addEmployee();
				break;
			case 2:
				service.viewAll();
				break;
			case 3:
				System.out.println("Enter employee Id to search:");
				int empId = sc.nextInt();
				service.searchEmployee(empId);
				break;
			case 4:
				service.updateEmployee();
				break;
			case 5:
				service.deleteEmployee();
				break;
			case 6:
				System.out.println("Exiting the System");
				break;
			default:
				System.out.println("Please enter a valid choice:");
				break;
			}

		} while (ch != 6);
		sc.close();
	}
}
