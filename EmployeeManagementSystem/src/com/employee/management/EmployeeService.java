package com.employee.management;

//service Module
import java.util.Scanner;

import java.util.ArrayList;

public class EmployeeService {

/**
* Creating ArrayList to store Employee Objects Stores all employee records in
* the ArrayList
*/
	ArrayList<Employee> employees = new ArrayList<>();

	Scanner sc = new Scanner(System.in);

// Method to add employee to the ArrayList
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

// Creating a new Employee object using the details entered by the user.
		Employee employee = new Employee(id, name, age, dept, salary);

// Adding the Employee object to the ArrayList	
		employees.add(employee);

		System.out.println("Employee added successfullly");

	}

// Method to display the employee details	
	public void viewAll() {
		if (employees.isEmpty()) {
			System.out.println("There are no employee currently listed");
		} else {
//Using enhanced for loop(For Each loop) to traverse all the records in the ArrayList			
			for (Employee emp : employees) {

				System.out.println("EMployee Details :" + emp.toString());
			}
		}
	}

	public void searchEmployee(int empId) {
		System.out.println("Enter the Employee Id to search");

		for (Employee emp : employees) {
//Using getters to access elements of the object			
			if (emp.getId() == empId) {
//Displaying the whole record stored in the temporary variable 'emp' when the Id matches.
				System.out.println(emp);
				break;
			} else {
				System.out.println("Employee not found");
			}

		}
	}

	public void updateEmployee() {

//Method to update Employee record		
		System.out.println("Do you want to update all the employee ?(Yes/NO)");
		String choice = sc.nextLine();
		if (choice.equalsIgnoreCase("YES")) {
//Updating all the records using enhanced for loop			
			updateAll();
		} else if (choice.equalsIgnoreCase("NO")) {
//Updating single record with matching id 			
			updateSingle();
		}

	}

	public void deleteEmployee() {
		System.out.println("Enter Employee Id to delete:");
		int id = sc.nextInt();
		sc.nextLine();
		for (Employee emp : employees) {
			if (id == emp.getId()) {

				System.out.println("Empoyee found :-");
				System.out.println("\n" + emp.toString());
//Accepting user choice to delete or not
				System.out.println("Are you sure you want to delete this employee (YES/NO)");
				String ch = sc.nextLine();

				if (ch.equalsIgnoreCase("YES")) {
					System.out.println("Deleting the employee...");
//Method that removes the employee record from the ArrayList					
					employees.remove(emp);
					System.out.println("Employee deleted!");
				} else {
					System.out.println("Deltion process cancelled.");
				}
				break;
			}
		}
	}

//Method to check if the employee already exist under the same Id
	public void checkEmployee(int empId) {
		System.out.println("Enter the Employee Id to search");

		for (Employee emp : employees) {
			if (emp.getId() == empId) {
				System.out.println("Employee ID " + empId + " already exists, try with another Id");
				Main main = new Main();
				main.menu();
				break;
			}

		}
	}

//Method tp update all the records	
	public void updateAll() {

		System.out.println("Please select what you want to update:");
		System.out.println("\n1.Employee Name\n2.Employee Age\n3.Employee Department\n4.Employee Salary");
		int choice = sc.nextInt();
		sc.nextLine();
		for (Employee emp : employees) {

			System.out.println("Employee Details :");
			System.out.println(emp);

			switch (choice) {

			case 1:

				System.out.println("Please enter the updated name: ");
				String ename = sc.nextLine();
				emp.setName(ename);
				System.out.println("Updating Employee Name...");
				System.out.println("Name updated");
				System.out.println("Updated name :" + emp.getName());
				break;

			case 2:

				System.out.println("Please enter updated age:");
				int age = sc.nextInt();
				emp.setAge(age);
				sc.nextLine();
				System.out.println("Updating Employee Age...");
				System.out.println("Age updated");
				System.out.println("Updated Age :" + emp.getAge());
				break;

			case 3:

				System.out.println("Please enter updated department:");
				String dpt = sc.nextLine();
				emp.setDept(dpt);
				System.out.println("Updating Employee Department...");
				System.out.println("Department updated");
				System.out.println("Updated Department :" + emp.getDept());
				break;

			case 4:

				System.out.println("Please enter updated salary:");
				double salary = sc.nextDouble();
				sc.nextDouble();
				emp.setSalary(salary);
				System.out.println("Updating Employee Salary...");
				System.out.println("Salary updated");
				System.out.println("Updated Salary :" + emp.getSalary());
				break;

			default:
				System.out.println("Invalid choice! Please select between 1-4");

			}
		}
	}

//Method to update a single record
	public void updateSingle() {
		System.out.println("Enter the Id of the employee to update:");
		int id = sc.nextInt();
		sc.nextLine();
		System.out.println("Please select what you want to update:");
		System.out.println("\n1.Employee Name\n2.Employee Age\n3.Employee Department\n4.Employee Salary");
		int choice = sc.nextInt();
		sc.nextLine();
		for (Employee emp : employees) {

			if (id == emp.getId()) {
				System.out.println("Employee Details :");
				System.out.println(emp);

				switch (choice) {

				case 1:

					System.out.println("Please enter the updated name: ");
					String ename = sc.nextLine();
					emp.setName(ename);
					System.out.println("Updating Employee Name...");
					System.out.println("Name updated");
					System.out.println("Updated name :" + emp.getName());
					break;

				case 2:

					System.out.println("Please enter updated age:");
					int age = sc.nextInt();
					emp.setAge(age);
					sc.nextLine();
					System.out.println("Updating Employee Age...");
					System.out.println("Age updated");
					System.out.println("Updated Age :" + emp.getAge());
					break;

				case 3:

					System.out.println("Please enter updated department:");
					String dpt = sc.nextLine();
					emp.setDept(dpt);
					System.out.println("Updating Employee Department...");
					System.out.println("Department updated");
					System.out.println("Updated Department :" + emp.getDept());
					break;

				case 4:

					System.out.println("Please enter updated salary:");
					double salary = sc.nextDouble();
					sc.nextDouble();
					emp.setSalary(salary);
					System.out.println("Updating Employee Salary...");
					System.out.println("Salary updated");
					System.out.println("Updated Salary :" + emp.getSalary());
					break;

				default:
					System.out.println("Invalid choice! Please select between 1-4");

				}
			}
		}
	}

}
