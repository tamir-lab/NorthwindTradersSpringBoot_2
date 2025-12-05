package com.pluralsight.NorthwindTradersSpringBoot_2;

import com.pluralsight.NorthwindTradersSpringBoot_2.models.Product;
import com.pluralsight.NorthwindTradersSpringBoot_2.services.ProductService;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

import java.util.List;
import java.util.Scanner;

@SpringBootApplication
public class NorthwindTradersSpringBoot2Application {

	public static void main(String[] args) {
		ApplicationContext context = SpringApplication.run(NorthwindTradersSpringBoot2Application.class, args);
        ProductService productService = context.getBean(ProductService.class);

        Scanner scanner = new Scanner(System.in); // Scanner for reading user input.
        int choice;
        do {
            // Displaying the menu options to the user.
            System.out.println("========== Menu options ==========");
            System.out.println("1. List Products");
            System.out.println("2. Add Product");
            System.out.println("3. Update Product");
            System.out.println("4. Delete Product");
            System.out.println("5. Search Product");
            System.out.println("0. Exit");
            System.out.print("Enter your choice: ");
            choice = scanner.nextInt();
            scanner.nextLine(); // Consumes the newline character after the integer input.

            // Handling user's choice with switch-case.
            switch (choice) {
                case 1:
                    listProducts(productService);
                    break;
                case 2:
                    addProduct(scanner, productService);
                    break;
                case 3:
                    updateProduct(scanner, productService);
                    break;
                case 4:
                    deleteProduct(scanner, productService);
                    break;
                case 5:
                    searchProduct(scanner, productService);
                    break;
                case 0:
                    System.out.println("Exiting...");
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        } while (choice != 0); // Repeat until user chooses to exit.

        scanner.close(); // Closing the scanner resource.
	}

    private static void updateProduct(Scanner scanner, ProductService productService) {
        System.out.print("Enter the product ID to update: ");
        int productId = scanner.nextInt();
        scanner.nextLine(); // Consumes the newline character.

        Product existingProduct = productService.getProductById(productId);
        if (existingProduct == null) {
            System.out.println("Product not found.\n");
            return;
        }

        System.out.print("Enter product name: ");
        String productName = scanner.nextLine();
        System.out.println("Enter category id: ");
        int categoryId = scanner.nextInt();
        scanner.nextLine();
        System.out.print("Enter product price: ");
        double unitPrice = scanner.nextDouble();
        scanner.nextLine();

        Product updatedTransaction = new Product( productName, categoryId, unitPrice);
        productService.updateProduct(productId, updatedTransaction); // Updates the transaction.

        System.out.println("Transaction updated successfully.\n");

    }

    private static void listProducts(ProductService productService) {
        System.out.println("========== List of Products ==========");
        List<Product> transactions = productService.getAllProducts();
        for (Product transaction : transactions) {
            System.out.println(transaction);
        }
        System.out.println();
    }
    private static void addProduct( Scanner scanner, ProductService productService) {

        System.out.print("Enter product name: ");
        String productName = scanner.nextLine();
        System.out.println("Enter category id: ");
        int categoryId = scanner.nextInt();
        scanner.nextLine();
        System.out.print("Enter product price: ");
        double unitPrice = scanner.nextDouble();
        scanner.nextLine();

        Product product = new Product( productName, categoryId, unitPrice);
        Product newTransaction = productService.addProduct(product); // Adds the transaction to the service.

        System.out.println("Product added successfully.\n");
        System.out.println(newTransaction);
        System.out.println();
    }
    private static void deleteProduct( Scanner scanner, ProductService productService) {
        System.out.print("Enter the transaction ID to delete: ");
        int productId = scanner.nextInt();
        scanner.nextLine(); // Consumes the newline character.

        Product existingTransaction = productService.getProductById(productId);
        if (existingTransaction == null) {
            System.out.println("Transaction not found.\n");
            return;
        }

        productService.deleteProduct(productId); // Deletes the transaction.

        System.out.println("Transaction deleted successfully.\n");
    }
    private static void searchProduct( Scanner scanner, ProductService productService) {
    }
}


