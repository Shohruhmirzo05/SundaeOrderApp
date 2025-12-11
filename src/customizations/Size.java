package customizations;

public enum Size implements Customization {
    SMALL("Small", 0.8),
    MEDIUM("Medium", 1.0),
    LARGE("Large", 1.3);

    private final String displayName;
    private final double multiplier;

    Size(String displayName, double multiplier) {
        this.displayName = displayName;
        this.multiplier = multiplier;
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
        return 0.0;
    }

    @Override
    public double getMultiplier() {
        return multiplier;
    }

    @Override
    public String getType() {
        return "Size";
    }
}
