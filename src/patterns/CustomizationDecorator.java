package patterns;

import customizations.Customization;
import customizations.Size;
import models.Product;

/**
 * Concrete Decorator - applies customizations to Sundae.
 */
public class CustomizationDecorator extends SundaeDecorator {
    private Customization customization;

    public CustomizationDecorator(Product decoratedProduct, Customization customization) {
        super(decoratedProduct);
        this.customization = customization;
    }

    @Override
    public double getPrice() {
        double basePrice = decoratedProduct.getPrice();

        if (customization instanceof Size) {
            return basePrice * customization.getMultiplier();
        }
        return basePrice + customization.getPrice();
    }

    @Override
    public String getDescription() {
        String baseDescription = decoratedProduct.getDescription();

        if (customization.getName().equals("NONE")) {
            return baseDescription;
        }
        return baseDescription + " + " + customization.getDisplayName();
    }

    public Customization getCustomization() {
        return customization;
    }
}
