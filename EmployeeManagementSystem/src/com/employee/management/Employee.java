package com.employee.management;
//Entity Module
public class Employee {                                                    //Entity /Object Type
	private int employeeId;
	private String name;
	private int age;
	private String dept;
	private double salary;
	
	public Employee(int employeeId,String name,int age,String dept,double salary) {   //Constructor 
		this.employeeId = employeeId;
		this.name = name;
		this.age = age;
		this.dept = dept;
		this.salary = salary;
	}
	
	public int getId() {
		return employeeId;
	}
	

	public void setId(int employeeId) {
		this.employeeId = employeeId;
	}
	
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	
	public int getAge() {
		return age;
	}
	public void setAge(int age) {
		this.age = age;
	}
	
	public String getDept() {
		return dept;
	}
	public void setDept(String dept) {
		this.dept = dept;
	}
	
	public double getSalary() {
		return salary;
	}
	public void setSalary(double salary) {
		this.salary = salary;
	}
	
	@Override
	public String toString() {                                       // toString method to increase code readability 
		return "Employee [employeeId=" + employeeId + ", name=" + name + ", age=" + age + ", dept=" + dept + ", salary="
				+ salary + "]";
	}

}
