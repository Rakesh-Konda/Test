package com;

public class Employee {
	
	private Employee() {
		
	}
	
	private static Employee emp = null;
	
	//have to give static bcz in theTest class we have to access with Employee
	public static Employee getEmpObj() {
		if (emp==null) {
			emp= new Employee();
			return emp;
		}else {
			return emp;
		}
		
	}
	
	
public add Emp(){

System.out.println("New Employee Added");
}
	
	

}
