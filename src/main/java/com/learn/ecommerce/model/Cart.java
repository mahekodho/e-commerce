package com.learn.ecommerce.model;

import jakarta.servlet.http.HttpSession;

import java.io.Serializable;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * The shopping cart.
 *
 * WHERE IS IT STORED?  In the HttpSession, NOT in the database.
 *   - HTTP itself has no memory: every request is independent.
 *   - Tomcat gives each visitor a cookie called JSESSIONID.
 *   - With that cookie Tomcat finds the visitor's HttpSession object
 *     (a Map kept in server memory) on every request.
 *   - We put one Cart object into that session.
 * Only when the customer places the order do we save it to the database.
 *
 * "implements Serializable": Tomcat may save sessions to disk on shutdown,
 * so everything we put in a session should be Serializable.
 */
public class Cart implements Serializable {

    /** Session key under which the cart is stored. */
    public static final String SESSION_KEY = "cart";

    // key = product id. LinkedHashMap keeps the order in which items were added.
    private final Map<Integer, CartItem> items = new LinkedHashMap<>();

    /** Gets the cart from the session, or creates an empty one the first time. */
    public static Cart fromSession(HttpSession session) {
        Cart cart = (Cart) session.getAttribute(SESSION_KEY);
        if (cart == null) {
            cart = new Cart();
            session.setAttribute(SESSION_KEY, cart);
        }
        return cart;
    }

    /** Adds a product. If it is already in the cart, the quantity increases. */
    public void add(Product product, int quantity) {
        CartItem existing = items.get(product.getId());
        if (existing == null) {
            items.put(product.getId(), new CartItem(product, quantity));
        } else {
            existing.setQuantity(existing.getQuantity() + quantity);
        }
    }

    /** Sets a new quantity. Quantity 0 (or less) removes the item. */
    public void update(int productId, int quantity) {
        if (quantity <= 0) {
            remove(productId);
        } else if (items.containsKey(productId)) {
            items.get(productId).setQuantity(quantity);
        }
    }

    public void remove(int productId) {
        items.remove(productId);
    }

    public void clear() {
        items.clear();
    }

    public Collection<CartItem> getItems() {
        return items.values();
    }

    public boolean isEmpty() {
        return items.isEmpty();
    }

    /** Total number of pieces (shown on the cart badge in the header). */
    public int getItemCount() {
        int count = 0;
        for (CartItem item : items.values()) {
            count += item.getQuantity();
        }
        return count;
    }

    /** Sum of all line totals. */
    public double getTotal() {
        double total = 0;
        for (CartItem item : items.values()) {
            total += item.getLineTotal();
        }
        return total;
    }
}
