package models;

/**
 * Abstract base class for all products.
 * Demonstrates Abstraction OOP principle.
 */
public abstract class Product {
    protected String name;
    protected String description;
    protected double basePrice;

    public Product(String name, String description, double basePrice) {
        this.name = name;
        this.description = description;
        this.basePrice = basePrice;
    }

    public abstract double getPrice();

    public abstract String getDescription();

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getBasePrice() {
        return basePrice;
    }

    public void setBasePrice(double basePrice) {
        this.basePrice = basePrice;
    }
}
