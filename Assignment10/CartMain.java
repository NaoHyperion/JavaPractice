package Assignment10;

import java.util.*;

public class CartMain {
    public static void main(String[] args) {
        Scanner console = new Scanner(System.in);
        giveIntro();

        Inventory inventory = buildInventory();
        System.out.println("The inventory of the shop:");
        System.out.print(inventory);
        System.out.println();
        Cart cart = new Cart();

        fillCart(inventory, cart);
        printCart(cart);
        removeItem(inventory, cart, console);
        printCart(cart);

        console.close();
    }

    public static void giveIntro() {
        System.out.println("This program fills a shopping cart with products of a shop.");
        System.out.println("The shop keeps its products in a list, and the cart keeps them in a map.");
        System.out.println();
    }

    // Builds the inventory of the shop with six products.
    public static Inventory buildInventory() {
        Inventory inventory = new Inventory();
        inventory.add(new Product("Milk", 3.00, 10));
        inventory.add(new Product("Bread", 2.50, 8));
        inventory.add(new Product("Apple", 0.50, 20));
        inventory.add(new Product("Cheese", 4.25, 5));
        inventory.add(new Product("Rice", 1.75, 3));
        inventory.add(new Product("Soap", 2.20, 6));
        return inventory;
    }

    // Puts the items in the shopping list (with an array of product names and an array of quantities) into the cart. 
    // A product that the inventory does not find prints "Sorry, we do not sell Pizza." 
    // A product that the cart refuses due to exceeding the stock prints "Sorry, we only have 3 Rice in stock."
    public static void fillCart(Inventory inventory, Cart cart) {
        String[] names = {"Milk", "Bread", "Apple", "Milk", "Pizza", "Rice", "Cheese", "Apple"};
        int[] amounts = {2, 1, 2, 1, 1, 4, 1, 4};
        //TODO 1 - an index loop over both arrays; scan each name with inventory.find (null: the shop does not sell it);
        //         cart.add returns false if the stock is not enough
        System.out.println();
    }

    // Prints the receipt, the number of items and the total price of the cart.
    public static void printCart(Cart cart) {
        System.out.println("Your cart:");
        //TODO 2 - print the receipt, then "Total for n items: $x.xx" (use printf)
        System.out.println();
    }

    // Asks for the name of a product and removes it from the cart. 
    // Prints "Removed 6 Apple." or "There is no Soap in the cart." 
    // Then prints how much milk is in the cart.
    public static void removeItem(Inventory inventory, Cart cart, Scanner console) {
        System.out.print("Remove which item? ");
        String name = console.next();
        //TODO 3 - find the product (it can be null); remove it from the cart and print the message;
        //         then print "Milk in the cart: " and its quantity
        System.out.println();
    }
}
