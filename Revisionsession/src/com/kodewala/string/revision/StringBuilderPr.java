package com.kodewala.string.revision;

public class StringBuilderPr {

	public static void main(String[] args) {
		StringBuilder  query =  new StringBuilder(" SELECT * FROM employees WHERE 1 = 1 ");
		
		boolean filterByDepartment= true;
		
		if(filterByDepartment) {
			query.append("AND Department = 'IT' ");
		}
		
		boolean filterBySalary = true;
		
		if(filterBySalary) {
			query.append("AND salary > 50000 ");
		}
		
		System.out.println(query.toString());
	}
}
