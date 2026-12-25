package com.kodewala.revision.oops.constructor;

public class Database {

	
	String dbName, user, password;
	
	
	Database() {
		this("myDb","root", "1234");
	}
	
	
	
	Database(String dbName, String user, String password) {
		this.dbName = dbName;
		this.user = user;
		this.password = password;
		connect();
	}
	
	void connect() {
		System.out.println("Connecting to DB: " + dbName + " as " + user);
	}
	
	
	public static void main(String[] args) {
		Database db = new Database();
		Database db2 = new Database("ProfileDb", "root", "5678");
	}
}
