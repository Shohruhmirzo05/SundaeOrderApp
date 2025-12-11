package customizations;

public enum Sauce implements Customization {
    CHOCOLATE("Chocolate Sauce", 0.75),
    CARAMEL("Caramel Sauce", 0.75),
    STRAWBERRY("Strawberry Sauce", 0.75),
    NONE("No Sauce", 0.00);

    private final String displayName;
    private final double price;

    Sauce(String displayName, double price) {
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
        return "Sauce";
    }
}
