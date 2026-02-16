package org.example.product.ui;

import org.example.product.dao.ProductDao;
import org.example.product.dao.ProductDaoImpl;
import org.example.product.entity.Product;

import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;

public class UserInterface {

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        ProductDao dao = new ProductDaoImpl();
        boolean exit = false;
        do {
            System.out.println("\n=== Product Menu ===");
            System.out.println("1. Add product");
            System.out.println("2. List all products");
            System.out.println("3. Find by brand");
            System.out.println("4. Find by category");
            System.out.println("5. Find by name");
            System.out.println("6. Find by price range");
            System.out.println("7. Sort by price (asc)");
            System.out.println("8. Sort by price (desc)");
            System.out.println("9. Exit");
            System.out.print("Choose an option: ");

            String input = sc.nextLine().trim();
            int choice;
            try {
                choice = Integer.parseInt(input);
            } catch (NumberFormatException nfe) {
                System.out.println("Invalid number, please try again.");
                continue;
            }

            switch (choice) {
                case 1 -> { // Add product
                    System.out.print("Name: ");
                    String name = sc.nextLine().trim();
                    double price = readDouble(sc, "Price: ");
                    System.out.print("Brand: ");
                    String brand = sc.nextLine().trim();
                    System.out.print("Category: ");
                    String category = sc.nextLine().trim();
                    int rating = readInt(sc, "Rating (int): ");
                    int discount = readInt(sc, "Discount percentage (int): ");

                    Product p = new Product(name, price, brand, category, rating, discount);
                    dao.addProduct(p);
                    System.out.println("Product added (check DB).\n");
                }
                case 2 -> { // List all
                    List<Product> list = dao.findAll();
                    printProducts(list);
                }
                case 3 -> { // Find by brand
                    System.out.print("Brand to search: ");
                    String b = sc.nextLine().trim();
                    List<Product> list = dao.findByBrand(b);
                    printProducts(list);
                }
                case 4 -> { // Find by category
                    System.out.print("Category to search: ");
                    String c = sc.nextLine().trim();
                    List<Product> list = dao.findByCategory(c);
                    printProducts(list);
                }
                case 5 -> { // Find by name
                    System.out.print("Name to search: ");
                    String n = sc.nextLine().trim();
                    List<Product> list = dao.findByName(n);
                    printProducts(list);
                }
                case 6 -> { // Price range
                    double min = readDouble(sc, "Min price: ");
                    double max = readDouble(sc, "Max price: ");
                    List<Product> list = dao.findByPriceRange(min, max);
                    printProducts(list);
                }
                case 7 -> { // Sort asc
                    List<Product> list = dao.sortByPriceAsc();
                    printProducts(list);
                }
                case 8 -> { // Sort desc
                    List<Product> list = dao.sortByPriceDesc();
                    printProducts(list);
                }
                case 9 -> {
                    System.out.println("Exiting...");
                    exit = true;
                }
                default -> System.out.println("Unknown option. Try again.");
            }
        } while (!exit);
        sc.close();
    }

    private static void printProducts(List<Product> list) {
        if (list == null || list.isEmpty()) {
            System.out.println("No products found.");
            return;
        }
        System.out.println("\n--- Products ---");
        for (Product p : list) {
            System.out.printf("ID: %d | Name: %s | Price: %.2f | Brand: %s | Category: %s | Rating: %d | Discount: %d%%\n",
                    p.getId(), p.getName(), p.getPrice(), p.getBrand(), p.getCategory(), p.getRating(), p.getDiscountPercentage());
        }
        System.out.println("--- end ---\n");
    }

    private static double readDouble(Scanner sc, String prompt) {
        while (true) {
            System.out.print(prompt);
            String s = sc.nextLine().trim();
            try {
                return Double.parseDouble(s);
            } catch (NumberFormatException e) {
                System.out.println("Invalid number, please try again.");
            }
        }
    }

    private static int readInt(Scanner sc, String prompt) {
        while (true) {
            System.out.print(prompt);
            String s = sc.nextLine().trim();
            try {
                return Integer.parseInt(s);
            } catch (NumberFormatException e) {
                System.out.println("Invalid integer, please try again.");
            }
        }
    }
}
