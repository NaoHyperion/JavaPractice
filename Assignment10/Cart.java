package Assignment10;

import java.util.*;

// A shopping cart. The cart is a Map<Product, Integer> with products and the quantity chosen by the customer.
public class Cart {
    private Map<Product, Integer> items;   // the cart: product -> quantity, in alphabetical order of the products

    // Constructs an empty cart.
    public Cart() {
        //TODO 1 - create the empty TreeMap<Product, Integer> in the field items (Product is Comparable, so the map is sorted)
    }

    // Adds the quantity of the product to the cart and returns true.
    // In case the demanded quantity exceeds the stock, do not change the cart and returns false.
    public boolean add(Product product, int quantity) {
        //TODO 2 - the new quantity is the old one (getOrDefault, 0 if there is none) plus the added one;
        throw new UnsupportedOperationException("Method add() not yet implemented");
    }

    // Returns the quantity of the product in the cart, or 0 if the product is not in the cart.
    public int quantityOf(Product product) {
        //TODO 3 - one line: getOrDefault
        throw new UnsupportedOperationException("Method quantityOf() not yet implemented");
    }

    // Removes the product from the cart and returns the quantity that was in the cart, or 0 if it was not there.
    public int remove(Product product) {
        //TODO 4 - the remove method of a map returns the old value, or null if the key was not there.
        throw new UnsupportedOperationException("Method remove() not yet implemented");
    }

    // Returns the total number of items in the cart, such as 11 for 6 apples, 3 milk, 1 bread and 1 cheese.
    public int itemCount() {
        //TODO 5 - a for-each loop over items.values()
        throw new UnsupportedOperationException("Method itemCount() not yet implemented");
    }

    // Returns the total price of everything in the cart.
    public double getTotal() {
        //TODO 6 - a for-each loop over items.keySet(); the line total is the quantity of the product times product.getPrice()
        throw new UnsupportedOperationException("Method getTotal() not yet implemented");
    }

    // Prints one line per product in alphabetical order: the name, the quantity, the price and the line total.
    public void printReceipt() {
        //TODO 7 - a for-each loop over items.entrySet()
        //use this format for each line: System.out.printf("%-8s %2d x $%.2f = $%6.2f%n", name, quantity, price, lineTotal);
        throw new UnsupportedOperationException("Method printReceipt() not yet implemented");
    }
}
