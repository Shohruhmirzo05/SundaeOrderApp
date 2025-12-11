package patterns;

import models.Product;

/**
 * Abstract Decorator - part of Decorator pattern (Structural).
 */
public abstract class SundaeDecorator extends Product {
    protected Product decoratedProduct;

    public SundaeDecorator(Product decoratedProduct) {
        super(decoratedProduct.getName(), "", decoratedProduct.getBasePrice());
        this.decoratedProduct = decoratedProduct;
    }

    @Override
    public double getPrice() {
        return decoratedProduct.getPrice();
    }

    @Override
    public String getDescription() {
        return decoratedProduct.getDescription();
    }

    public Product getDecoratedProduct() {
        return decoratedProduct;
    }
}
