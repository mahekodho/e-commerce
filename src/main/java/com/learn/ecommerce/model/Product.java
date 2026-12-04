package com.learn.ecommerce.model;

import java.io.Serializable;

/**
 * MODEL class: one row of the "products" table as a Java object.
 *
 * It is a simple "JavaBean": private fields + public getters/setters.
 * JSP pages read the getters, e.g.  ${product.name}  calls getName().
 *
 * Note on money: we use double to keep the code simple (our prices are whole
 * rupees). Real banking/shop systems use java.math.BigDecimal because double
 * can give tiny rounding errors (0.1 + 0.2 = 0.30000000000000004).
 */
public class Product implements Serializable {

    private int id;
    private String name;
    private String description;
    private String category;
    private double price;
    private String image;   // path of the picture, e.g. "images/tshirt.svg"

    public Product() {
    }

    public Product(int id, String name, String description, String category, double price, String image) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.category = category;
        this.price = price;
        this.image = image;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }

    public String getImage() { return image; }
    public void setImage(String image) { this.image = image; }
}
