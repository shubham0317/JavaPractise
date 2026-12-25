
package com.kodewala.ecommerce.main;

import java.util.Scanner;

public class InputHandler {

    private final Scanner scanner;

    // Constructor injection
    public InputHandler(Scanner scanner) {

        if (scanner == null) {
            throw new IllegalArgumentException("Scanner cannot be null!");
        }

        this.scanner = scanner;
    }

    // Read integer
    public int readInt(String message) {

        while (true) {

            System.out.print(message);

            String input = scanner.nextLine().trim();

            try {
                return Integer.parseInt(input);

            } catch (NumberFormatException e) {
                System.out.println(
                    "Invalid input! Please enter a valid integer."
                );
            }
        }
    }

    // Read decimal number
    public double readDouble(String message) {

        while (true) {

            System.out.print(message);

            String input = scanner.nextLine().trim();

            try {
                double value = Double.parseDouble(input);

                if (Double.isFinite(value)) {
                    return value;
                }

                System.out.println("Please enter a finite number.");

            } catch (NumberFormatException e) {
                System.out.println(
                    "Invalid input! Please enter a valid decimal number."
                );
            }
        }
    }

    // Read non-empty string
    public String readString(String message) {

        while (true) {

            System.out.print(message);

            String value = scanner.nextLine().trim();

            if (!value.isEmpty()) {
                return value;
            }

            System.out.println(
                "Input cannot be empty. Please try again."
            );
        }
    }

    // Read positive integer
    public int readPositiveInt(String message) {

        while (true) {

            int value = readInt(message);

            if (value > 0) {
                return value;
            }

            System.out.println(
                "Please enter a number greater than zero."
            );
        }
    }
}
