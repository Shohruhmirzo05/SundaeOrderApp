package patterns;

import customizations.*;
import models.Product;
import models.Sundae;
import observers.OrderObserver;
import observers.OrderSubject;

import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

/**
 * Singleton Order class - ensures only one order exists at a time.
 * Implements OrderSubject for Observer pattern notifications.
 */
public class Order implements OrderSubject {
    private static Order instance;
    private Product currentProduct;
    private Stack<Product> history;
    private List<Customization> appliedCustomizations;
    private List<OrderObserver> observers;
    private boolean isPlaced;
    private boolean isCancelled;

    private Order() {
        this.history = new Stack<>();
        this.appliedCustomizations = new ArrayList<>();
        this.observers = new ArrayList<>();
        this.isPlaced = false;
        this.isCancelled = false;
    }

    public static synchronized Order getInstance() {
        if (instance == null) {
            instance = new Order();
        }
        return instance;
    }

    public static void resetOrder() {
        instance = new Order();
    }

    public void startOrder(BaseFlavor baseFlavor) {
        this.currentProduct = new Sundae(baseFlavor);
        this.history.clear();
        this.appliedCustomizations.clear();
        this.appliedCustomizations.add(baseFlavor);
        this.isPlaced = false;
        this.isCancelled = false;

        notifyObservers(buildNotificationMessage("Base flavor selected"));
    }

    public boolean applyCustomization(Customization customization) {
        if (currentProduct == null) {
            return false;
        }

        if (!validateCustomization(customization)) {
            return false;
        }

        history.push(currentProduct);
        currentProduct = new CustomizationDecorator(currentProduct, customization);
        appliedCustomizations.add(customization);

        notifyObservers(buildNotificationMessage(customization.getType() + " customization applied"));
        return true;
    }

    // Validates mutually exclusive customizations (Small size + Extra Scoop)
    private boolean validateCustomization(Customization customization) {
        if (customization instanceof Size && customization == Size.SMALL) {
            for (Customization applied : appliedCustomizations) {
                if (applied == Topping.EXTRA_SCOOP) {
                    notifyObservers("❌ ERROR: Small size is not available with Extra Scoop topping!\n" +
                            "Please choose a different size or undo the Extra Scoop topping.");
                    return false;
                }
            }
        }

        if (customization == Topping.EXTRA_SCOOP) {
            for (Customization applied : appliedCustomizations) {
                if (applied == Size.SMALL) {
                    notifyObservers("❌ ERROR: Extra Scoop cannot be added to Small size!\n" +
                            "Please undo the size selection first, or choose a different topping.");
                    return false;
                }
            }
        }

        return true;
    }

    public boolean undoLastCustomization() {
        if (history.isEmpty()) {
            notifyObservers("❌ Cannot undo: No previous customizations to undo.");
            return false;
        }

        currentProduct = history.pop();

        if (!appliedCustomizations.isEmpty()) {
            Customization removed = appliedCustomizations.remove(appliedCustomizations.size() - 1);
            notifyObservers("↩️ UNDO: Removed " + removed.getDisplayName() + "\n\n" +
                    buildNotificationMessage("Customization undone"));
        }

        return true;
    }

    public void placeOrder() {
        this.isPlaced = true;
        notifyObservers(buildOrderConfirmation());
    }

    public void cancelOrder() {
        this.isCancelled = true;
        notifyObservers("❌ ORDER CANCELLED\n\nYour order has been cancelled. Thank you for visiting!");
    }

    private String buildNotificationMessage(String action) {
        StringBuilder sb = new StringBuilder();
        sb.append("✅ ").append(action).append("\n\n");
        sb.append("📋 Current Order:\n");
        sb.append("   ").append(currentProduct.getDescription()).append("\n\n");
        sb.append("💰 Current Price: $").append(String.format("%.2f", currentProduct.getPrice()));
        return sb.toString();
    }

    private String buildOrderConfirmation() {
        StringBuilder sb = new StringBuilder();
        sb.append("🎉 ORDER PLACED SUCCESSFULLY!\n\n");
        sb.append("═══════════════════════════════════════\n");
        sb.append("         YOUR SUNDAE ORDER\n");
        sb.append("═══════════════════════════════════════\n\n");
        sb.append("🍨 ").append(currentProduct.getDescription()).append("\n\n");
        sb.append("Customizations:\n");
        for (Customization c : appliedCustomizations) {
            if (!c.getName().equals("NONE")) {
                sb.append("   • ").append(c.getType()).append(": ").append(c.getDisplayName()).append("\n");
            }
        }
        sb.append("\n═══════════════════════════════════════\n");
        sb.append("💵 TOTAL: $").append(String.format("%.2f", currentProduct.getPrice())).append("\n");
        sb.append("═══════════════════════════════════════\n\n");
        sb.append("Thank you for your order! Enjoy your sundae! 🍨");
        return sb.toString();
    }

    @Override
    public void attach(OrderObserver observer) {
        observers.add(observer);
    }

    @Override
    public void detach(OrderObserver observer) {
        observers.remove(observer);
    }

    @Override
    public void notifyObservers(String message) {
        for (OrderObserver observer : observers) {
            observer.update(message);
        }
    }

    public Product getCurrentProduct() {
        return currentProduct;
    }

    public boolean isPlaced() {
        return isPlaced;
    }

    public boolean isCancelled() {
        return isCancelled;
    }

    public List<Customization> getAppliedCustomizations() {
        return new ArrayList<>(appliedCustomizations);
    }

    public boolean canUndo() {
        return !history.isEmpty();
    }

    public boolean hasCustomizationType(String type) {
        for (Customization c : appliedCustomizations) {
            if (c.getType().equals(type)) {
                return true;
            }
        }
        return false;
    }
}
