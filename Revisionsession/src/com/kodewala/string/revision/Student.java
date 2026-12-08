package com.kodewala.string.revision;

public class Student implements Cloneable{

	private String name;
	private int rollNum;
	private String dep;
	
	public Student(String name, int rollNum, String dep) {
		super();
		this.name = name;
		this.rollNum = rollNum;
		this.dep = dep;
	}
	
	public Student() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	
	@Override
	public int hashCode() {
		return this.name.hashCode();
	}
	
	@Override
	public boolean equals(Object o) {
		Student s = (Student) o;
		return this.name.equals(s.name);
	}
	
	
	public Object clone() throws CloneNotSupportedException {
		return super.clone();
	}
	
	
	
}
