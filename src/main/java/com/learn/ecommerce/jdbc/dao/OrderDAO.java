package com.learn.ecommerce.jdbc.dao;

import com.learn.ecommerce.jdbc.JDBCConnection;
import com.learn.ecommerce.model.Order;
import com.learn.ecommerce.model.OrderItem;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

/**
 * DAO for orders: saves an order (with its items) and reads it back.
 */
public class OrderDAO {

    /**
     * Saves the order and all its items, and returns the new order id.
     *
     * TRANSACTION: we insert into TWO tables (orders + order_items).
     * Either ALL rows must be saved, or NONE. Otherwise a crash in the middle
     * could leave an order without items. So we:
     *   1. turn auto-commit OFF   (changes are not final yet)
     *   2. run all INSERTs
     *   3. commit()   -> everything becomes permanent
     *      rollback() -> on any error, undo everything
     */
    public int save(Order order) throws SQLException {
        String orderSql = "INSERT INTO orders (customer_name, email, phone, address, city, total_amount, status) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?)";
        String itemSql = "INSERT INTO order_items (order_id, product_id, product_name, unit_price, quantity, line_total) "
                + "VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection conn = JDBCConnection.getConnection()) {
            conn.setAutoCommit(false);                                   // 1. start transaction
            try {
                // ---- insert the order row and ask for the generated id ----
                int orderId;
                try (PreparedStatement ps = conn.prepareStatement(orderSql, Statement.RETURN_GENERATED_KEYS)) {
                    ps.setString(1, order.getCustomerName());
                    ps.setString(2, order.getEmail());
                    ps.setString(3, order.getPhone());
                    ps.setString(4, order.getAddress());
                    ps.setString(5, order.getCity());
                    ps.setDouble(6, order.getTotalAmount());
                    ps.setString(7, "PLACED");
                    ps.executeUpdate();

                    try (ResultSet keys = ps.getGeneratedKeys()) {
                        keys.next();
                        orderId = keys.getInt(1);   // the AUTOINCREMENT id
                    }
                }

                // ---- insert every item, sent together as one "batch" ----
                try (PreparedStatement ps = conn.prepareStatement(itemSql)) {
                    for (OrderItem item : order.getItems()) {
                        ps.setInt(1, orderId);
                        ps.setInt(2, item.getProductId());
                        ps.setString(3, item.getProductName());
                        ps.setDouble(4, item.getUnitPrice());
                        ps.setInt(5, item.getQuantity());
                        ps.setDouble(6, item.getLineTotal());
                        ps.addBatch();
                    }
                    ps.executeBatch();
                }

                conn.commit();                                           // 3. all good: save
                order.setId(orderId);
                return orderId;

            } catch (SQLException e) {
                conn.rollback();                                         // 3. error: undo
                throw e;
            }
        }
    }

    /** Loads an order and its items. Returns null if the id does not exist. */
    public Order findById(int id) throws SQLException {
        String orderSql = "SELECT * FROM orders WHERE id = ?";
        String itemSql = "SELECT * FROM order_items WHERE order_id = ? ORDER BY id";

        try (Connection conn = JDBCConnection.getConnection()) {
            Order order;
            try (PreparedStatement ps = conn.prepareStatement(orderSql)) {
                ps.setInt(1, id);
                try (ResultSet rs = ps.executeQuery()) {
                    if (!rs.next()) {
                        return null;
                    }
                    order = new Order();
                    order.setId(rs.getInt("id"));
                    order.setCustomerName(rs.getString("customer_name"));
                    order.setEmail(rs.getString("email"));
                    order.setPhone(rs.getString("phone"));
                    order.setAddress(rs.getString("address"));
                    order.setCity(rs.getString("city"));
                    order.setTotalAmount(rs.getDouble("total_amount"));
                    order.setStatus(rs.getString("status"));
                    order.setCreatedAt(rs.getString("created_at"));
                }
            }

            try (PreparedStatement ps = conn.prepareStatement(itemSql)) {
                ps.setInt(1, id);
                try (ResultSet rs = ps.executeQuery()) {
                    while (rs.next()) {
                        OrderItem item = new OrderItem();
                        item.setId(rs.getInt("id"));
                        item.setOrderId(rs.getInt("order_id"));
                        item.setProductId(rs.getInt("product_id"));
                        item.setProductName(rs.getString("product_name"));
                        item.setUnitPrice(rs.getDouble("unit_price"));
                        item.setQuantity(rs.getInt("quantity"));
                        item.setLineTotal(rs.getDouble("line_total"));
                        order.getItems().add(item);
                    }
                }
            }
            return order;
        }
    }
}
