package com.sms.model;

public class Student{
	private int id;
	private String name;
	private int age;
	private String course;
	
	// constructors
	
	//public Student() {}
	
	public Student(int id, String name,int age,String course ) {
		this.id= id;
		this.name= name;
		this.age= age;
		this.course= course;
		
		
	}
	
	public Student(String name,int age,String course) {
		this.name= name;
		this.age= age;
		this.course=course;
	
	}
	
	// getters and setters 
	public int getId() {
		return id;
	}
	public void setid(int id) {
		this.id=id;
	
	}
	public String getName() {
		return name;
	}
	public void setname(String name) {
		this.name=name;
	}
	public int getAge() {
		return age;
	}
	public void setage(int age) {
		this.age=age;
	}
	public String getCourse() {
		return course;
	}
	public void Setcourse(String course) {
		this.course=course;
	}
	
}