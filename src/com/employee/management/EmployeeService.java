package com.employee.management;

import java.util.Scanner;

import java.util.ArrayList;

public class EmployeeService {


	ArrayList<Employee> employees = new ArrayList<>();

	 
	Scanner sc = new Scanner(System.in);
	public void addEmployee() {
		System.out.println("Enter the following details:-");
		System.out.println("Enter employee ID:");
		int id = sc.nextInt();
		sc.nextLine();
		checkEmployee(id);
		
		System.out.println("Enter employee Name:");
		String name = sc.nextLine();
		
		System.out.println("Enter employee Age :");
		int age = sc.nextInt();
		sc.nextLine();
		
		System.out.println("Enter employee Department :");
		String dept = sc.nextLine();
		
		System.out.println("Enter employee Salary :");
		double salary = sc.nextDouble();
		
		
		Employee employee = new Employee(id,name,age,dept,salary);
		
		
		employees.add(employee);
		
		System.out.println("Employee added successfullly");
		
	}
	
	public void viewAll() {
		if(employees.isEmpty()) {
			System.out.println("There are no employee currently listed");
		}
		else{
			for(Employee emp : employees) {
		
			System.out.println("Empoloyee Id: "+emp.getId());
			System.out.println("Employee Name: "+emp.getName());
			System.out.println("Employee Age: "+emp.getAge());
			System.out.println("Employee Department: "+emp.getDept());
			System.out.println("Employee Salary: "+emp.getSalary());
			}
		}
	}
	
	public void searchEmployee(int empId) {
		System.out.println("Enter the Employee Id to search");
		
		for(Employee emp : employees) {
			if (emp.getId() == empId ) {
				System.out.println(emp);
				break;
			}
			else {
				System.out.println("Employee not found");
			}
			
		}
	}
	
	public void updateEmployee() {
		
		System.out.println("Enter the Id of the employee to update:");
		int id = sc.nextInt();
		
		for(Employee emp : employees) {
			if (id == emp.getId()) {
				System.out.println("Employee Details :");
				System.out.println(emp);
				System.out.println("Please select what you want to update:");
				System.out.println("\n1.Employee Name\n2.Employee Age\n3.Employee Department\n4.Employee Salary");
				int choice = sc.nextInt();
				sc.nextLine();
				switch (choice) {
				
				case 1:
					
					System.out.println("Please enter the updated name: ");
					String ename = sc.nextLine();
					emp.setName(ename);
					System.out.println("Updating Employee Name...");
					System.out.println("Name updated");
					System.out.println("Updated name :"+emp.getName());
					break;
				
				case 2:
					
					System.out.println("Please enter updated age:");
					int age = sc.nextInt();
					emp.setAge(age);
					sc.nextLine();
					System.out.println("Updating Employee Age...");
					System.out.println("Age updated");
					System.out.println("Updated Age :"+emp.getAge());
					break;
					
				case 3:
					
					System.out.println("Please enter updated department:");
					String dpt = sc.nextLine();
					emp.setDept(dpt);
					System.out.println("Updating Employee Department...");
					System.out.println("Department updated");
					System.out.println("Updated Department :"+emp.getDept());
					break;
					
				case 4:
					
					System.out.println("Please enter updated salary:");
					double salary = sc.nextDouble();
					sc.nextDouble();
					emp.setSalary(salary);
					System.out.println("Updating Employee Salary...");
					System.out.println("Salary updated");
					System.out.println("Updated Salary :"+emp.getSalary());
					break;
				
				default:
					System.out.println("Invalid choice! Please select between 1-4");
					
				}
			}
		}
		
		
	}
	
	public void deleteEmployee() {
		System.out.println("Enter Employee Id to delete:");
		int id = sc.nextInt();
		sc.nextLine();
		for(Employee emp : employees) {
			if(id == emp.getId()) {
				
				System.out.println("Empoyee found :-");
				System.out.println("\nEmpoloyee Id: "+emp.getId());
				System.out.println("Employee Name: "+emp.getName());
				System.out.println("Employee Age: "+emp.getAge());
				System.out.println("Employee Department: "+emp.getDept());
				System.out.println("Employee Salary: "+emp.getSalary());
				System.out.println("Are you sure you want to delete this employee (YES/NO)");
				String ch = sc.nextLine();
				
				
				if (ch.equalsIgnoreCase("YES")) {
					System.out.println("Deleting the employee...");
					employees.remove(emp);
					System.out.println("Employee deleted!");
				}
				else {
					System.out.println("Deltion process cancelled.");
				}
				break;
			}
		}
	}
	public void checkEmployee(int empId) {
		System.out.println("Enter the Employee Id to search");
		
		for(Employee emp : employees) {
			if (emp.getId() == empId ) {
				System.out.println("Employee ID "+empId+" already exists, try with another Id");
				Main main = new Main();
				main.menu();
				break;
			}
			
		}
	}

}
