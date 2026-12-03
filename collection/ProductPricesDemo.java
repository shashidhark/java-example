import java.util.Set;
import java.util.TreeSet;

public class ProductPricesDemo {
    public static void main(String[] args) {
        // Initialize a TreeSet to store product prices (automatically sorted, no duplicates)
        Set<Double> productPrices = new TreeSet<>();

        // 1. Add multiple prices (in arbitrary order, including a duplicate)
        productPrices.add(499.99);
        productPrices.add(120.50);
        productPrices.add(1299.00);
        productPrices.add(249.75);
        productPrices.add(85.00);
        productPrices.add(249.75); // Duplicate ignored automatically by Set

        System.out.println("Initial Product Prices (Sorted): " + productPrices);

        // 2. Remove a specified price
        double priceToRemove = 120.50;
        boolean isRemoved = productPrices.remove(priceToRemove);
        System.out.println("Removed price ₹" + priceToRemove + ": " + isRemoved);

        // 3. Search for a price
        double searchPrice = 499.99;
        if (productPrices.contains(searchPrice)) {
            System.out.println("Price ₹" + searchPrice + " is available in the catalog.");
        } else {
            System.out.println("Price ₹" + searchPrice + " was not found.");
        }

        // 4. Display all remaining prices in ascending sorted order
        System.out.println("\nFinal Product Prices (Ascending Order):");
        for (Double price : productPrices) {
            System.out.println("- ₹" + price);
        }
    }
}