package com.kodewala.collections10.comparableClass;

public class Employee implements Comparable<Employee>{

	private String empID;
	private String empName;
	private String empLastName;
	
	public Employee(String empID, String empName, String empLastName) {
		super();
		this.empID = empID;
		this.empName = empName;
		this.empLastName = empLastName;
	}
	
	@Override
	public int compareTo(Employee e) {
		
		int result = this.empName.compareTo(e.empName);
		
		if(result == 0) {
			return this.empLastName.compareTo(e.empLastName);
		}
		return this.empName.compareTo(e.empName);
	}

	@Override
	public String toString() {
		return "Employee [empID=" + empID + ", empName=" + empName + ", empLastName=" + empLastName + "]";
	}
	
	@Override
	public int hashCode() {
		return this.empID.hashCode();
	}
	
	@Override
	public boolean equals(Object o) {
		Employee e = (Employee) o;
		return this.empID.equals(e.empID);
	}
	
	
	
}
