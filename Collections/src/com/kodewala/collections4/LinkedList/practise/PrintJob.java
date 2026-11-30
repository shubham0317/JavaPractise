package com.kodewala.collections4.LinkedList.practise;

public class PrintJob {

	private int jobId;
	private String customerName;
	private String fileName;
	private int pages;
	
	public PrintJob(int jobId, String customerName, String fileName, int pages) {
		super();
		this.jobId = jobId;
		this.customerName = customerName;
		this.fileName = fileName;
		this.pages = pages;
	}

	public int getJobId() {
		return jobId;
	}

	public void setJobId(int jobId) {
		this.jobId = jobId;
	}

	public String getCustomerName() {
		return customerName;
	}

	public void setCustomerName(String customerNme) {
		this.customerName = customerNme;
	}

	public String getFileName() {
		return fileName;
	}

	public void setFileName(String fileName) {
		this.fileName = fileName;
	}

	public int getPages() {
		return pages;
	}

	public void setPages(int pages) {
		this.pages = pages;
	}
	
	 @Override
	    public String toString() {
	        return "Job ID: " + jobId +
	               ", Customer: " + customerName +
	               ", File: " + fileName +
	               ", Pages: " + pages;
	    }
}
