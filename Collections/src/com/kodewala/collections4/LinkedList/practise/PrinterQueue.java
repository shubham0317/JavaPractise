package com.kodewala.collections4.LinkedList.practise;

import java.util.LinkedList;

public class PrinterQueue {

	private LinkedList<PrintJob> queue = new LinkedList<>();
	
	public void addJob(PrintJob job) {
		queue.add(job);
		
		System.out.println("Job added Sucessfully: " + job.getJobId());
	}
	
	public void processJob() {
		
		if(queue.isEmpty()) {
			System.out.println("No pending print jobs");
			return;
		}
		
		PrintJob job = queue.removeFirst();
		
		System.out.println("\nProcessing Print Job:");
        System.out.println(job);
        System.out.println("Printing completed!");
        
	}
	
	public void cancelJob(int jobId) {
		
		boolean removed =  queue.removeIf(job -> job.getJobId() == jobId);
		
		if(removed) {
		     System.out.println("Job cancelled: " + jobId);
        } else {
            System.out.println("Job not found: " + jobId);
        }
	}
	
	public void displayQueue() {
		if (queue.isEmpty()) {
            System.out.println("No pending jobs.");
            return;
        }

        System.out.println("\nPending Print Jobs:");
        
        for(PrintJob job: queue) {
        	System.out.println(job);
        }
	}
	
	public int getPendingJobsCount() {
		return queue.size();
	}
	
}
