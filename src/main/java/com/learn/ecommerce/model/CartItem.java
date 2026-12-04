package com.learn.ecommerce.model;

import java.io.Serializable;

/**
 * One line in the shopping cart: a product and how many of it.
 */
public class CartItem implements Serializable {

    private final Product product;
    private int quantity;

    public CartItem(Product product, int quantity) {
        this.product = product;
        this.quantity = quantity;
    }

    public Product getProduct() { return product; }

    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }

    /** price x quantity. In JSP:  ${item.lineTotal} */
    public double getLineTotal() {
        return product.getPrice() * quantity;
    }
}
