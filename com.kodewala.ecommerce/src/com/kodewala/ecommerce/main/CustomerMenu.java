
package com.kodewala.ecommerce.main;

import java.util.List;

import com.kodewala.ecommerce.exception.CartItemNotFoundException;
import com.kodewala.ecommerce.exception.CustomerAlreadyExistsException;
import com.kodewala.ecommerce.exception.CustomerNotFoundException;
import com.kodewala.ecommerce.exception.InsufficientStockException;
import com.kodewala.ecommerce.exception.InvalidOrderException;
import com.kodewala.ecommerce.exception.OrderNotFoundException;
import com.kodewala.ecommerce.exception.ProductNotFoundException;
import com.kodewala.ecommerce.model.CartItem;
import com.kodewala.ecommerce.model.Customer;
import com.kodewala.ecommerce.model.Order;
import com.kodewala.ecommerce.model.Product;
import com.kodewala.ecommerce.service.CartService;
import com.kodewala.ecommerce.service.CustomerService;
import com.kodewala.ecommerce.service.OrderService;
import com.kodewala.ecommerce.service.ProductService;


public class CustomerMenu {

    private final InputHandler inputHandler;
    private final CustomerService customerService;
    private final ProductService productService;
    private final CartService cartService;
    private final OrderService orderService;


    // Constructor injection
    public CustomerMenu(
            InputHandler inputHandler,
            CustomerService customerService,
            ProductService productService,
            CartService cartService,
            OrderService orderService) {

        if (inputHandler == null || customerService == null
                || productService == null || cartService == null
                || orderService == null) {

            throw new IllegalArgumentException(
                    "Dependencies cannot be null!");
        }

        this.inputHandler = inputHandler;
        this.customerService = customerService;
        this.productService = productService;
        this.cartService = cartService;
        this.orderService = orderService;
    }


    // Customer menu loop
    public void showMenu() {

        boolean running = true;

        while (running) {

            displayMenu();

            int choice = inputHandler.readInt("Enter your choice: ");

            switch (choice) {

                case 1:
                    registerCustomer();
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
                    addToCart();
                    break;

                case 6:
                    removeFromCart();
                    break;

                case 7:
                    viewCart();
                    break;

                case 8:
                    viewCartTotal();
                    break;

                case 9:
                    clearCart();
                    break;

                case 10:
                    placeOrder();
                    break;

                case 11:
                    viewOrderById();
                    break;

                case 12:
                    viewOrderHistory();
                    break;

                case 13:
                    cancelOrder();
                    break;

                case 14:
                    System.out.println("Returning to Main Menu...");
                    running = false;
                    break;

                default:
                    System.out.println(
                            "Invalid choice! Select between 1 and 14.");
            }
        }
    }


    // Display customer menu
    private void displayMenu() {

        System.out.println("\n================================");
        System.out.println("         CUSTOMER MENU");
        System.out.println("================================");
        System.out.println("1. Register Customer");
        System.out.println("2. View All Products");
        System.out.println("3. Search Product By ID");
        System.out.println("4. Search Products By Name");
        System.out.println("5. Add Product To Cart");
        System.out.println("6. Remove Product From Cart");
        System.out.println("7. View Cart");
        System.out.println("8. View Cart Total");
        System.out.println("9. Clear Cart");
        System.out.println("10. Place Order");
        System.out.println("11. View Order By ID");
        System.out.println("12. View My Order History");
        System.out.println("13. Cancel Order");
        System.out.println("14. Back to Main Menu");
        System.out.println("================================");
    }


    // 1. Register customer
    private void registerCustomer() {

        System.out.println("\n===== CUSTOMER REGISTRATION =====");

        try {

            int id = inputHandler.readPositiveInt("Enter Customer ID: ");

            String name = inputHandler.readString("Enter Name: ");

            String email = inputHandler.readString("Enter Email: ");

            String mobile = inputHandler.readString("Enter Mobile: ");

            String address = inputHandler.readString("Enter Address: ");

            Customer customer = customerService.registerCustomer(
                    id, name, email, mobile, address);

            System.out.println("Customer registered successfully!");
            System.out.println("Welcome, " + customer.getName());

        } catch (CustomerAlreadyExistsException
                | IllegalArgumentException e) {

            System.out.println("Registration failed: " + e.getMessage());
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

        System.out.println("\n===== SEARCH PRODUCT =====");

        try {

            int productId =
                    inputHandler.readPositiveInt("Enter Product ID: ");

            Product product = productService.getProductById(productId);

            printProduct(product);

        } catch (ProductNotFoundException
                | IllegalArgumentException e) {

            System.out.println(e.getMessage());
        }
    }


    // 4. Search products by name
    private void searchProductsByName() {

        System.out.println("\n===== SEARCH PRODUCTS BY NAME =====");

        try {

            String name =
                    inputHandler.readString("Enter Product Name: ");

            List<Product> products = productService.getProductByName(name);

            for (Product product : products) {
                printProduct(product);
            }

        } catch (ProductNotFoundException
                | IllegalArgumentException e) {

            System.out.println(e.getMessage());
        }
    }


    // 5. Add product to cart
    private void addToCart() {

        System.out.println("\n===== ADD PRODUCT TO CART =====");

        try {

            int customerId =
                    inputHandler.readPositiveInt("Enter Customer ID: ");

            int productId =
                    inputHandler.readPositiveInt("Enter Product ID: ");

            int quantity =
                    inputHandler.readPositiveInt("Enter Quantity: ");

            cartService.addItemToCart(
                    customerId, productId, quantity);

            System.out.println("Product added to cart successfully!");

        } catch (CustomerNotFoundException
                | ProductNotFoundException
                | InsufficientStockException
                | IllegalArgumentException e) {

            System.out.println("Unable to add product: " + e.getMessage());
        }
    }


    // 6. Remove product from cart
    private void removeFromCart() {

        System.out.println("\n===== REMOVE PRODUCT FROM CART =====");

        try {

            int customerId =
                    inputHandler.readPositiveInt("Enter Customer ID: ");

            int productId =
                    inputHandler.readPositiveInt("Enter Product ID: ");

            cartService.removeItemFromCart(customerId, productId);

            System.out.println("Product removed from cart successfully!");

        } catch (CustomerNotFoundException
                | CartItemNotFoundException
                | IllegalArgumentException e) {

            System.out.println("Unable to remove product: " + e.getMessage());
        }
    }


    // 7. View cart
    private void viewCart() {

        System.out.println("\n===== YOUR CART =====");

        try {

            int customerId =
                    inputHandler.readPositiveInt("Enter Customer ID: ");

            List<CartItem> items = cartService.viewCart(customerId);

            if (items.isEmpty()) {
                System.out.println("Your cart is empty.");
                return;
            }

            for (CartItem item : items) {
                printCartItem(item);
            }

        } catch (CustomerNotFoundException
                | IllegalArgumentException e) {

            System.out.println(e.getMessage());
        }
    }


    // 8. View cart total
    private void viewCartTotal() {

        System.out.println("\n===== CART TOTAL =====");

        try {

            int customerId =
                    inputHandler.readPositiveInt("Enter Customer ID: ");

            double total = cartService.calculateCartTotal(customerId);

            System.out.println("Cart Total: " + total);

        } catch (CustomerNotFoundException
                | IllegalArgumentException e) {

            System.out.println(e.getMessage());
        }
    }


    // 9. Clear cart
    private void clearCart() {

        System.out.println("\n===== CLEAR CART =====");

        try {

            int customerId =
                    inputHandler.readPositiveInt("Enter Customer ID: ");
            
            

            cartService.clearCart(customerId);

            System.out.println("Cart cleared successfully!");

        } catch (CustomerNotFoundException
                | IllegalArgumentException e) {

            System.out.println(e.getMessage());
        }
    }


    // 10. Place order
    private void placeOrder() {

        System.out.println("\n===== PLACE ORDER =====");

        try {

            int customerId =
                    inputHandler.readPositiveInt("Enter Customer ID: ");

            Order order = orderService.placeOrder(customerId);

            System.out.println("Order placed successfully!");

            printOrder(order);

        } catch (CustomerNotFoundException
                | ProductNotFoundException
                | InsufficientStockException
                | InvalidOrderException
                | IllegalArgumentException e) {

            System.out.println("Unable to place order: " + e.getMessage());
        }
    }


    // 11. View order by ID
    private void viewOrderById() {

        System.out.println("\n===== SEARCH ORDER =====");

        try {

            int customerId =
                    inputHandler.readPositiveInt("Enter Customer ID: ");

            int orderId =
                    inputHandler.readPositiveInt("Enter Order ID: ");

            Order order = orderService.getOrderById(orderId);

            // Ensure the order belongs to this customer
            if (order.getCustomerId() != customerId) {

                System.out.println(
                        "This order does not belong to this customer.");

                return;
            }

            printOrder(order);

        } catch (CustomerNotFoundException
                | OrderNotFoundException
                | IllegalArgumentException e) {

            System.out.println(e.getMessage());
        }
    }


    // 12. View customer order history
    private void viewOrderHistory() {

        System.out.println("\n===== ORDER HISTORY =====");

        try {

            int customerId =
                    inputHandler.readPositiveInt("Enter Customer ID: ");

            List<Order> orders =
                    orderService.getOrdersByCustomerId(customerId);

            if (orders.isEmpty()) {

                System.out.println("You haven't placed any orders yet.");
                return;
            }

            for (Order order : orders) {
                printOrder(order);
            }

        } catch (CustomerNotFoundException
                | IllegalArgumentException e) {

            System.out.println(e.getMessage());
        }
    }


    // 13. Cancel order
    private void cancelOrder() {

        System.out.println("\n===== CANCEL ORDER =====");

        try {

            int customerId =
                    inputHandler.readPositiveInt("Enter Customer ID: ");

            int orderId =
                    inputHandler.readPositiveInt("Enter Order ID: ");

            Order order = orderService.getOrderById(orderId);

            // Verify order ownership
            if (order.getCustomerId() != customerId) {

                System.out.println(
                        "This order does not belong to this customer.");

                return;
            }

            orderService.cancelOrder(orderId);

            System.out.println("Order cancelled successfully!");

        } catch (CustomerNotFoundException
                | OrderNotFoundException
                | ProductNotFoundException
                | InvalidOrderException
                | IllegalArgumentException e) {

            System.out.println("Unable to cancel order: " + e.getMessage());
        }
    }


    // Helper method: Display product
    private void printProduct(Product product) {

        System.out.println("--------------------------------");
        System.out.println("Product ID : " + product.getProductId());
        System.out.println("Name       : " + product.getProductName());
        System.out.println("Category   : " + product.getCategory());
        System.out.println("Brand      : " + product.getBrand());
        System.out.println("Price      : " + product.getPrice());
        System.out.println("Stock      : " + product.getQuantity());
        System.out.println("--------------------------------");
    }


    // Helper method: Display cart item
    private void printCartItem(CartItem item) {

        System.out.println("--------------------------------");
        System.out.println("Product ID : " + item.getProductId());
        System.out.println("Name       : " + item.getProductName());
        System.out.println("Price      : " + item.getPrice());
        System.out.println("Quantity   : " + item.getQuantity());
        System.out.println("Total      : " + item.getTotalPrice());
        System.out.println("--------------------------------");
    }


    // Helper method: Display order
    private void printOrder(Order order) {

        System.out.println("\n--------------------------------");
        System.out.println("Order ID    : " + order.getOrderId());
        System.out.println("Customer ID : " + order.getCustomerId());
        System.out.println("Total       : " + order.getTotalAmount());
        System.out.println("Status      : " + order.getOrderStatus());
        System.out.println("Order Date  : " + order.getOrderDate());

        System.out.println("\nOrder Items:");

        for (CartItem item : order.getItems()) {
            printCartItem(item);
        }

        System.out.println("--------------------------------");
    }
}
