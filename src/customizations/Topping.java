package customizations;

public enum Topping implements Customization {
    NUTS("Crushed Nuts", 0.50),
    SPRINKLES("Rainbow Sprinkles", 0.50),
    FRUIT("Fresh Fruit", 0.75),
    EXTRA_SCOOP("Extra Scoop", 1.50);

    private final String displayName;
    private final double price;

    Topping(String displayName, double price) {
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
        return "Topping";
    }
}
