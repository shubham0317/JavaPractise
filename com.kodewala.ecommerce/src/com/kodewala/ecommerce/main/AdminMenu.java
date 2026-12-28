
package com.kodewala.ecommerce.main;

import java.time.format.DateTimeFormatter;
import java.util.List;

import com.kodewala.ecommerce.enums.OrderStatus;
import com.kodewala.ecommerce.exception.CustomerNotFoundException;
import com.kodewala.ecommerce.exception.InvalidOrderException;
import com.kodewala.ecommerce.exception.OrderNotFoundException;
import com.kodewala.ecommerce.exception.ProductNotFoundException;

import com.kodewala.ecommerce.model.Product;
import com.kodewala.ecommerce.model.Customer;
import com.kodewala.ecommerce.model.Order;

import com.kodewala.ecommerce.service.ProductService;
import com.kodewala.ecommerce.service.CustomerService;
import com.kodewala.ecommerce.service.OrderService;

public class AdminMenu {

    private final InputHandler inputHandler;
    private final ProductService productService;
    private final CustomerService customerService;
    private final OrderService orderService;

    public AdminMenu(
            InputHandler inputHandler,
            ProductService productService,
            CustomerService customerService,
            OrderService orderService) {

        if (inputHandler == null || productService == null
                || customerService == null || orderService == null) {
            throw new IllegalArgumentException("Dependencies cannot be null!");
        }

        this.inputHandler = inputHandler;
        this.productService = productService;
        this.customerService = customerService;
        this.orderService = orderService;
    }

    // Admin menu loop
    public void showMenu() {

        boolean running = true;

        while (running) {

            displayMenu();

            int choice = inputHandler.readInt("Enter your choice: ");

            switch (choice) {

                case 1:
                    addProduct();
                    break;

                case 2:
                    viewAllProducts();
                    break;

                case 3:
                    searchProductById();
                    break;

                case 4:
                    searchProductsByName();
                    break;

                case 5:
                    searchProductsByCategory();
                    break;

                case 6:
                    updateProductPrice();
                    break;

                case 7:
                    updateProductQuantity();
                    break;

                case 8:
                    viewAllCustomers();
                    break;

                case 9:
                    searchCustomerById();
                    break;

                case 10:
                    viewAllOrders();
                    break;

                case 11:
                    updateOrderStatus();
                    break;

                case 12:
                    cancelOrder();
                    break;

                case 13:
                    System.out.println("Returning to Main Menu...");
                    running = false;
                    break;

                default:
                    System.out.println("Invalid choice! Select between 1 and 13.");
            }
        }
    }

    // Display admin menu
    private void displayMenu() {

        System.out.println("\n================================");
        System.out.println("           ADMIN MENU");
        System.out.println("================================");
        System.out.println("1. Add Product");
        System.out.println("2. View All Products");
        System.out.println("3. Search Product By ID");
        System.out.println("4. Search Products By Name");
        System.out.println("5. Search Products By Category");
        System.out.println("6. Update Product Price");
        System.out.println("7. Update Product Quantity");
        System.out.println("8. View All Customers");
        System.out.println("9. Search Customer By ID");
        System.out.println("10. View All Orders");
        System.out.println("11. Update Order Status");
        System.out.println("12. Cancel Order");
        System.out.println("13. Back to Main Menu");
        System.out.println("================================");
    }

    // 1. Add product
    private void addProduct() {

        System.out.println("\n===== ADD PRODUCT =====");

        try {
            int id = inputHandler.readPositiveInt("Enter Product ID: ");
            String name = inputHandler.readString("Enter Product Name: ");
            String category = inputHandler.readString("Enter Category: ");
            double price = inputHandler.readDouble("Enter Price: ");
            int quantity = inputHandler.readInt("Enter Quantity: ");
            String brand = inputHandler.readString("Enter Brand: ");

            Product product = new Product(
                    id, name, category, price, quantity, brand);

            productService.addProduct(product);

            System.out.println("Product added successfully!");

        } catch (IllegalArgumentException e) {
            System.out.println("Unable to add product: " + e.getMessage());
        }
    }

    // 2. View all products
    private void viewAllProducts() {

        System.out.println("\n===== ALL PRODUCTS =====");

        try {
            List<Product> products = productService.getAllProducts();

            for (Product product : products) {
                printProduct(product);
            }

        } catch (ProductNotFoundException e) {
            System.out.println("No products available.");
        }
    }

    // 3. Search product by ID
    private void searchProductById() {

        System.out.println("\n===== SEARCH PRODUCT BY ID =====");

        try {
            int id = inputHandler.readPositiveInt("Enter Product ID: ");

            Product product = productService.getProductById(id);

            printProduct(product);

        } catch (ProductNotFoundException | IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }

    // 4. Search products by name
    private void searchProductsByName() {

        System.out.println("\n===== SEARCH PRODUCT BY NAME =====");

        try {
            String name = inputHandler.readString("Enter Product Name: ");

            List<Product> products = productService.getProductByName(name);

            for (Product product : products) {
                printProduct(product);
            }

        } catch (ProductNotFoundException | IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }

    // 5. Search products by category
    private void searchProductsByCategory() {

        System.out.println("\n===== SEARCH PRODUCT BY CATEGORY =====");

        try {
            String category = inputHandler.readString("Enter Category: ");

            List<Product> products =
                    productService.getProductByCategory(category);

            for (Product product : products) {
                printProduct(product);
            }

        } catch (ProductNotFoundException | IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }

    // 6. Update product price
    private void updateProductPrice() {

        System.out.println("\n===== UPDATE PRODUCT PRICE =====");

        try {
            int id = inputHandler.readPositiveInt("Enter Product ID: ");
            double price = inputHandler.readDouble("Enter New Price: ");

            productService.updateProductPrice(id, price);

            System.out.println("Product price updated successfully!");

        } catch (ProductNotFoundException | IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }

    // 7. Update product quantity
    private void updateProductQuantity() {

        System.out.println("\n===== UPDATE PRODUCT QUANTITY =====");

        try {
            int id = inputHandler.readPositiveInt("Enter Product ID: ");
            int quantity = inputHandler.readInt("Enter New Quantity: ");

            productService.updateProductQuantity(id, quantity);

            System.out.println("Product quantity updated successfully!");

        } catch (ProductNotFoundException | IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }

    // 8. View all customers
    private void viewAllCustomers() {

        System.out.println("\n===== ALL CUSTOMERS =====");

        List<Customer> customers = customerService.getAllCustomers();

        if (customers.isEmpty()) {
            System.out.println("No customers registered.");
            return;
        }

        for (Customer customer : customers) {
            printCustomer(customer);
        }
    }

    // 9. Search customer by ID
    private void searchCustomerById() {

        System.out.println("\n===== SEARCH CUSTOMER BY ID =====");

        try {
            int id = inputHandler.readPositiveInt("Enter Customer ID: ");

            Customer customer = customerService.getCustomerById(id);

            printCustomer(customer);

        } catch (CustomerNotFoundException | IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }

    // 10. View all orders
    private void viewAllOrders() {

        System.out.println("\n===== ALL ORDERS =====");

        List<Order> orders = orderService.getAllOrders();

        if (orders.isEmpty()) {
            System.out.println("No orders available.");
            return;
        }

        for (Order order : orders) {
            printOrder(order);
        }
    }

    // 11. Update order status
    private void updateOrderStatus() {

        System.out.println("\n===== UPDATE ORDER STATUS =====");

        try {
            int orderId = inputHandler.readPositiveInt("Enter Order ID: ");

            System.out.println("Available statuses:");
            for (OrderStatus status : OrderStatus.values()) {
                System.out.println(status);
            }

            String statusInput =
                    inputHandler.readString("Enter New Status: ");

            OrderStatus newStatus = OrderStatus.valueOf(
                    statusInput.trim().toUpperCase());

            orderService.updateOrderStatus(orderId, newStatus);

            System.out.println("Order status updated successfully!");

        } catch (OrderNotFoundException
                | InvalidOrderException
                | IllegalArgumentException e) {

            System.out.println("Unable to update order: " + e.getMessage());
        }
    }

    // 12. Cancel order
    private void cancelOrder() {

        System.out.println("\n===== CANCEL ORDER =====");

        try {
            int orderId = inputHandler.readPositiveInt("Enter Order ID: ");

            orderService.cancelOrder(orderId);

            System.out.println("Order cancelled successfully!");

        } catch (OrderNotFoundException
                | InvalidOrderException
                | ProductNotFoundException
                | IllegalArgumentException e) {

            System.out.println("Unable to cancel order: " + e.getMessage());
        }
    }

    // Helper method to display product
    private void printProduct(Product product) {

        System.out.println("--------------------------------");
        System.out.println("Product ID : " + product.getProductId());
        System.out.println("Name       : " + product.getProductName());
        System.out.println("Category   : " + product.getCategory());
        System.out.println("Brand      : " + product.getBrand());
        System.out.println("Price      : " + product.getPrice());
        System.out.println("Quantity   : " + product.getQuantity());
        System.out.println("--------------------------------");
    }

    // Helper method to display customer
    private void printCustomer(Customer customer) {

        System.out.println("--------------------------------");
        System.out.println("Customer ID : " + customer.getCustomerId());
        System.out.println("Name        : " + customer.getName());
        System.out.println("Email       : " + customer.getEmail());
        System.out.println("Mobile      : " + customer.getMobile());
        System.out.println("Address     : " + customer.getAddress());
        System.out.println("--------------------------------");
    }

    // Helper method to display order
    private void printOrder(Order order) {

        DateTimeFormatter formatter =
                DateTimeFormatter.ofPattern("dd-MM-yyyy hh:mm a");

        System.out.println("--------------------------------");
        System.out.println("Order ID    : " + order.getOrderId());
        System.out.println("Customer ID : " + order.getCustomerId());
        System.out.println("Total       : " + order.getTotalAmount());
        System.out.println("Status      : " + order.getOrderStatus());
        System.out.println("Order Date  : " + order.getOrderDate().format(formatter));
        System.out.println("--------------------------------");
    }
}
