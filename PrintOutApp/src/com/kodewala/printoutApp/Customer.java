package com.kodewala.printoutApp;

import java.util.ArrayList;
import java.util.List;

public class Customer {

	private String customerId;
	private String customerName;
	private List<PrintDocument> documents;
	
	
	public Customer(String customerId, String customerName) {
		super();
		setCustomerId(customerId);
		setCustomerName(customerName);
		this.documents = new ArrayList<>();
	}

	public String getCustomerId() {
		return customerId;
	}
	
	public void setCustomerId(String customerId) {
		
		if(customerId == null || customerId.isBlank()) {
			throw new  IllegalArgumentException(" Customer Id could not be blank");
		}
		this.customerId = customerId;
	}
	public String getCustomerName() {
		
		return customerName;
	}
	public void setCustomerName(String customerName) {
		if(customerName == null || customerName.isBlank()) {
			throw new  IllegalArgumentException(" Customer Name could not be blank");
		}
		this.customerName = customerName;
	}
	public List<PrintDocument> getDocuments() {
		return List.copyOf(documents);
	}
	
	public void addDocument(PrintDocument document) {
   
		if(document ==  null) {
			throw new  NullPointerException("Document cannot be Null");
		}
		documents.add(document);
		System.out.println("Document added sucessfully");
		
	}
	
	public void displayCustomerDocuments() {

	    if (documents.isEmpty()) {
	        System.out.println("No documents found for this customer.");
	        return;
	    }

	    System.out.println("Customer ID: " + customerId);
	    System.out.println("Customer Name: " + customerName);
	    System.out.println("========== Customer Documents ==========");

	    for (PrintDocument document : documents) {
	        System.out.println("Document ID: " + document.getDocumentId());
	        System.out.println("File Name: " + document.getFileName());
	        System.out.println("File Type: " + document.getFileType());
	        System.out.println("Page Count: " + document.getPageCount());
	        System.out.println("File Size: " + document.getFileSizeMB() + " MB");
	        System.out.println("----------------------------------------");
	    }
	}
	
	
}
