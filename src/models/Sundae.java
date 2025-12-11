package models;

import customizations.BaseFlavor;

/**
 * Concrete Sundae product - demonstrates Inheritance.
 */
public class Sundae extends Product {
    private BaseFlavor baseFlavor;

    public Sundae(BaseFlavor baseFlavor) {
        super("Sundae", "Delicious ice cream sundae", baseFlavor.getPrice());
        this.baseFlavor = baseFlavor;
    }

    @Override
    public double getPrice() {
        return basePrice;
    }

    @Override
    public String getDescription() {
        return baseFlavor.getDisplayName() + " " + name;
    }

    public BaseFlavor getBaseFlavor() {
        return baseFlavor;
    }

    public void setBaseFlavor(BaseFlavor baseFlavor) {
        this.baseFlavor = baseFlavor;
        this.basePrice = baseFlavor.getPrice();
    }
}
