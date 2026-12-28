

package com.kodewala.ecommerce.main;

import java.io.IOException;
import java.util.Scanner;

import com.kodewala.ecommerce.repository.CustomerRepository;
import com.kodewala.ecommerce.repository.OrderRepository;
import com.kodewala.ecommerce.repository.ProductRepository;
import com.kodewala.ecommerce.service.CartService;
import com.kodewala.ecommerce.service.CustomerService;
import com.kodewala.ecommerce.service.OrderService;
import com.kodewala.ecommerce.service.ProductService;

public class Main {

    public static void main(String[] args) throws IOException, ClassNotFoundException {

        // 1. Input setup
        Scanner sc = new Scanner(System.in);
        InputHandler inputHandler = new InputHandler(sc);

        // 2. Repository setup
        CustomerRepository customerRepository = new CustomerRepository();
        ProductRepository productRepository = new ProductRepository();
        OrderRepository orderRepository = new OrderRepository();
        
        productRepository.loadProducts();
        customerRepository.loadCustomers();
        orderRepository.loadOrders();

        // 3. Service setup
        CustomerService customerService =
                new CustomerService(customerRepository);

        ProductService productService =
                new ProductService(productRepository);

        CartService cartService =
                new CartService(customerRepository, productRepository);

        OrderService orderService =
                new OrderService(
                        customerRepository,
                        productRepository,
                        orderRepository
                );

        // 4. Menu setup
        AdminMenu adminMenu = new AdminMenu(
                inputHandler,
                productService,
                customerService,
                orderService
        );

        CustomerMenu customerMenu = new CustomerMenu(
                inputHandler,
                customerService,
                productService,
                cartService,
                orderService
        );

        // 5. Application setup
        ConsoleApplication application = new ConsoleApplication(
                inputHandler,
                adminMenu,
                customerMenu
        );

        // 6. Start application
        application.start();
        
        
    }
}
