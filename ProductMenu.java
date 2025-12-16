package M3_Activity3;

import java.util.*;

public class ProductMenu {
	   
    public static void main(String[] args) {
    	Map<String, Double> products = new HashMap<>();
    	Scanner scanner = new Scanner(System.in);
        products.put("Laptop", 75000.00);
        products.put("Smartphone", 25000.00);
        products.put("Headphones", 1500.00);
        products.put("Keyboard", 800.00);
        products.put("Monitor", 7000.00);
      //  return products;
        
        while (true) {
        	 System.out.println("\n === Product Menu ===");
             System.out.println("1. Search a product");
             System.out.println("2. Add a product");
             System.out.println("3. Print all products and prices");
             System.out.println("4. Find the cheapest product");
             System.out.println("5. Exit");
             System.out.print("Select an option: ");

            String choice = scanner.nextLine().trim();
            switch (choice) {
                case "1":
                	System.out.print("Enter product name to search: ");
                    String searchName = scanner.nextLine().trim().toLowerCase();

                    if (searchName.isEmpty()) {
                    	System.out.println("Invalid input. Product name cannot be empty.");
                    }
                    
                    Double searchPrice = null;
                    for (Map.Entry<String, Double> searchEntry : products.entrySet()) {
                        if (searchEntry.getKey().equalsIgnoreCase(searchName)) {
                            searchPrice = searchEntry.getValue();
                            System.out.println("Price is: " + searchPrice);
                        }        
                    }                   
                    break;
                case "2":
                	System.out.print("Enter product name: ");
                    String addName = scanner.nextLine().trim();

                    System.out.print("Enter product price: ");
                    double addPrice = Double.parseDouble(scanner.nextLine().trim());
                    
                    products.put(addName, addPrice);
                    System.out.println("Product added successfully.");
                    break;
                case "3":
                	if (products.isEmpty()) {
                        System.out.println("No products available.");
                        return;
                    }
                	
                    System.out.println("\n--- Product List ---");
                    for (Map.Entry<String, Double> printEntry : products.entrySet()) {
                        System.out.printf("%-15s : ₱%.2f%n", printEntry.getKey(), printEntry.getValue());
                    }
                    break;
                case "4":
                	if (products.isEmpty()) {
                        System.out.println("No products available.");
                        return;
                    }
                	
                	 String cheapestProduct = null;
                     double cheapestPrice = Double.MAX_VALUE;

                     for (Map.Entry<String, Double> cheapestEntry : products.entrySet()) {
                         if (cheapestEntry.getValue() < cheapestPrice) {
                             cheapestPrice = cheapestEntry.getValue();
                             cheapestProduct = cheapestEntry.getKey();
                         }
                     }         
                     
                    System.out.println("Cheapeast product is " + cheapestProduct + " amounting " + cheapestPrice);
                    break;
                case "5":
                    System.out.println("Exiting program. Goodbye!");
                    scanner.close();
                    return;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }

}
