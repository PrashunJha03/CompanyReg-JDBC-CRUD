package com.company;

public class Employee {

	private int id;
	
	String name;
	String gender;
	String dept;
	String email;
	
	
	public Employee(String name, String gender, String dept, String email) {
		
		this.name = name;
		this.gender = gender;
		this.dept = dept;
		this.email = email;
	}
	
	public Employee(int id, String name, String gender,
            String dept, String email) {
		
		this.id = id;
		this.name = name;
		this.gender = gender;
		this.dept = dept;
		this.email = email;
		}


	public int getId()
	{
		return id;
	}
	
	public String getName() {
		return name;
	}


	public String getGender() {
		return gender;
	}


	public String getDept() {
		return dept;
	}


	public String getEmail() {
		return email;
	}

	public void setId(int id) {
	    this.id = id;
	}
	
	public void setName(String name) {
		this.name = name;
	}


	public void setGender(String gender) {
		this.gender = gender;
	}


	public void setDept(String dept) {
		this.dept = dept;
	}


	public void setEmail(String email) {
		this.email = email;
	}
	
	
	
}
