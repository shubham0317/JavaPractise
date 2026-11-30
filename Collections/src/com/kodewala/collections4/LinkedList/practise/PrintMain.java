package com.kodewala.collections4.LinkedList.practise;

public class PrintMain {

	public static void main(String[] args) {
		PrinterQueue printer = new PrinterQueue();

        // Create print jobs
        PrintJob job1 = new PrintJob(
            101, "Shubham", "Java.pdf", 10
        );

        PrintJob job2 = new PrintJob(
            102, "Rahul", "Resume.pdf", 5
        );

        PrintJob job3 = new PrintJob(
            103, "Aman", "Notes.pdf", 20
        );
        
        printer.addJob(job1);
        printer.addJob(job2);
        printer.addJob(job3);

        // Display pending jobs
        printer.displayQueue();
        
        System.out.println(
                "\nPending Jobs: " +
                printer.getPendingJobsCount()
            );
        printer.processJob();
        
        printer.displayQueue();
        printer.cancelJob(103);
        
        printer.displayQueue();

        
        System.out.println(
                "\nPending Jobs: " +
                printer.getPendingJobsCount()
            );
	}
}
