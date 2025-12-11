package customizations;

/**
 * Base flavor options - implements Customization (Polymorphism).
 */
public enum BaseFlavor implements Customization {
    VANILLA("Vanilla", 3.00),
    CHOCOLATE("Chocolate", 3.50),
    STRAWBERRY("Strawberry", 3.50),
    MIX("Mix (All Flavors)", 4.00);

    private final String displayName;
    private final double price;

    BaseFlavor(String displayName, double price) {
        this.displayName = displayName;
        this.price = price;
    }

    @Override
    public String getName() {
        return name();
    }

    @Override
    public String getDisplayName() {
        return displayName;
    }

    @Override
    public double getPrice() {
        return price;
    }

    @Override
    public double getMultiplier() {
        return 1.0;
    }

    @Override
    public String getType() {
        return "Base Flavor";
    }
}
