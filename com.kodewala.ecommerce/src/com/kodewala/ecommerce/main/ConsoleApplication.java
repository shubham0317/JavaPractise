package com.kodewala.ecommerce.main;

public class ConsoleApplication {

	
	private final InputHandler inputHandler;
	private final AdminMenu adminMenu;
	private final CustomerMenu customerMenu;
	
	public ConsoleApplication( InputHandler inputHandler, AdminMenu adminMenu, CustomerMenu customerMenu) {
		
		 if (inputHandler == null) {
		        throw new IllegalArgumentException("InputHandler cannot be null!");
		    }
		 if (adminMenu == null) {
			    throw new IllegalArgumentException("AdminMenu cannot be null!");
			}

		 if (customerMenu == null) {
			    throw new IllegalArgumentException("CustomerMenu cannot be null!");
		 }
		this.inputHandler = inputHandler;
		this.adminMenu = adminMenu;
		this.customerMenu = customerMenu;
	}
	
	public void start() {

	    boolean running = true;

	    while (running) {

	        displayMainMenu();

	        int choice = inputHandler.readInt("Enter your choice: ");

	        switch (choice) {

	            case 1:
	            	adminMenu.showMenu();
	                break;

	            case 2:
	            	customerMenu.showMenu();
	                break;

	            case 3:
	                System.out.println("Thank you for using E-Commerce System!");
	                running = false;
	                break;

	            default:
	                System.out.println("Invalid choice! Please select 1, 2, or 3.");
	        }
	    }
	}
	
	private void displayMainMenu() {
	    System.out.println("================================");
	    System.out.println("       E-COMMERCE SYSTEM");
	    System.out.println("================================");
	    System.out.println("1. Admin");
	    System.out.println("2. Customer");
	    System.out.println("3. Exit");
	    System.out.println("================================");
	}
}

