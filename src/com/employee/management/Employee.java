package com.employee.management;

public class Employee {
	private int employeeId;
	private String name;
	private int age;
	private String dept;
	private double salary;
	
	public Employee(int employeeId,String name,int age,String dept,double salary) {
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
	public String toString() {
		return "Employee [employeeId=" + employeeId + ", name=" + name + ", age=" + age + ", dept=" + dept + ", salary="
				+ salary + "]";
	}

}
