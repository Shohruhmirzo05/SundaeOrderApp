import customizations.*;
import observers.NotificationService;
import patterns.Order;

import java.util.Scanner;

/**
 * Sundae Order Application - Console-based ordering system.
 * 
 * Design Patterns: Singleton (Order), Decorator (Customizations), Observer (Notifications)
 * OOP Principles: Encapsulation, Inheritance, Abstraction, Polymorphism
 * 
 * @author Student ID: 00019141
 */
public class Main {
    private static Scanner scanner = new Scanner(System.in);
    private static Order order;

    public static void main(String[] args) {
        order = Order.getInstance();
        order.attach(new NotificationService());

        displayWelcome();
        startOrderingProcess();
        scanner.close();
    }

    private static void displayWelcome() {
        System.out.println("\n" + "═".repeat(60));
        System.out.println("    🍨 WELCOME TO THE SUNDAE ORDER SYSTEM 🍨");
        System.out.println("═".repeat(60));
        System.out.println("    Create your perfect custom sundae!");
        System.out.println("    Student ID: 00019141");
        System.out.println("═".repeat(60) + "\n");
    }

    private static void startOrderingProcess() {
        if (!selectBaseFlavor()) return;
        if (!selectSauce()) return;
        if (!selectTopping()) return;
        if (!selectSize()) return;
        confirmOrder();
    }

    private static boolean selectBaseFlavor() {
        System.out.println("\n📍 STEP 1: Choose your base flavor");
        System.out.println("-".repeat(40));
        
        BaseFlavor[] flavors = BaseFlavor.values();
        for (int i = 0; i < flavors.length; i++) {
            System.out.printf("%d. %s ($%.2f)%n", i + 1, flavors[i].getDisplayName(), flavors[i].getPrice());
        }
        System.out.println("0. Cancel Order");
        
        int choice = getValidChoice(0, flavors.length);
        
        if (choice == 0) {
            order.cancelOrder();
            return false;
        }
        
        order.startOrder(flavors[choice - 1]);
        return true;
    }

    private static boolean selectSauce() {
        System.out.println("\n📍 STEP 2: Choose your sauce");
        System.out.println("-".repeat(40));
        
        Sauce[] sauces = Sauce.values();
        for (int i = 0; i < sauces.length; i++) {
            String priceStr = sauces[i].getPrice() > 0 ? 
                    String.format(" (+$%.2f)", sauces[i].getPrice()) : " (Free)";
            System.out.printf("%d. %s%s%n", i + 1, sauces[i].getDisplayName(), priceStr);
        }
        System.out.println((sauces.length + 1) + ". ↩️  Undo last customization");
        System.out.println("0. Cancel Order");
        
        int choice = getValidChoice(0, sauces.length + 1);
        
        if (choice == 0) {
            order.cancelOrder();
            return false;
        }
        
        if (choice == sauces.length + 1) {
            if (order.undoLastCustomization()) {
                System.out.println("Returning to base flavor selection...\n");
                return selectBaseFlavor() && selectSauce();
            }
            return selectSauce();
        }
        
        order.applyCustomization(sauces[choice - 1]);
        return true;
    }

    private static boolean selectTopping() {
        System.out.println("\n📍 STEP 3: Choose your topping");
        System.out.println("-".repeat(40));
        
        Topping[] toppings = Topping.values();
        for (int i = 0; i < toppings.length; i++) {
            System.out.printf("%d. %s (+$%.2f)%n", i + 1, toppings[i].getDisplayName(), toppings[i].getPrice());
        }
        System.out.println((toppings.length + 1) + ". No topping");
        System.out.println((toppings.length + 2) + ". ↩️  Undo last customization");
        System.out.println("0. Cancel Order");
        
        int choice = getValidChoice(0, toppings.length + 2);
        
        if (choice == 0) {
            order.cancelOrder();
            return false;
        }
        
        if (choice == toppings.length + 2) {
            order.undoLastCustomization();
            return selectSauce() && selectTopping();
        }
        
        if (choice == toppings.length + 1) {
            return true;
        }
        
        if (!order.applyCustomization(toppings[choice - 1])) {
            return selectTopping();
        }
        return true;
    }

    private static boolean selectSize() {
        System.out.println("\n📍 STEP 4: Choose your size");
        System.out.println("-".repeat(40));
        
        Size[] sizes = Size.values();
        for (int i = 0; i < sizes.length; i++) {
            String multiplierStr;
            if (sizes[i].getMultiplier() < 1.0) {
                multiplierStr = String.format(" (%.0f%% of price)", sizes[i].getMultiplier() * 100);
            } else if (sizes[i].getMultiplier() > 1.0) {
                multiplierStr = String.format(" (+%.0f%% of price)", (sizes[i].getMultiplier() - 1) * 100);
            } else {
                multiplierStr = " (Standard price)";
            }
            System.out.printf("%d. %s%s%n", i + 1, sizes[i].getDisplayName(), multiplierStr);
        }
        System.out.println((sizes.length + 1) + ". ↩️  Undo last customization");
        System.out.println("0. Cancel Order");
        
        int choice = getValidChoice(0, sizes.length + 1);
        
        if (choice == 0) {
            order.cancelOrder();
            return false;
        }
        
        if (choice == sizes.length + 1) {
            order.undoLastCustomization();
            return selectTopping() && selectSize();
        }
        
        if (!order.applyCustomization(sizes[choice - 1])) {
            return selectSize();
        }
        return true;
    }

    private static void confirmOrder() {
        System.out.println("\n📍 FINAL STEP: Confirm your order");
        System.out.println("-".repeat(40));
        System.out.println("1. ✅ Place the order");
        System.out.println("2. ↩️  Undo last customization");
        System.out.println("3. ❌ Cancel the order");
        
        int choice = getValidChoice(1, 3);
        
        switch (choice) {
            case 1:
                order.placeOrder();
                break;
            case 2:
                order.undoLastCustomization();
                selectSize();
                confirmOrder();
                break;
            case 3:
                order.cancelOrder();
                break;
        }
    }

    private static int getValidChoice(int min, int max) {
        int choice = -1;
        while (choice < min || choice > max) {
            System.out.print("\nEnter your choice (" + min + "-" + max + "): ");
            try {
                choice = Integer.parseInt(scanner.nextLine().trim());
                if (choice < min || choice > max) {
                    System.out.println("⚠️  Invalid choice. Please enter a number between " + min + " and " + max);
                }
            } catch (NumberFormatException e) {
                System.out.println("⚠️  Please enter a valid number.");
            }
        }
        return choice;
    }
}