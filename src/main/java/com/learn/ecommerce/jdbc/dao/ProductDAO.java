package com.learn.ecommerce.jdbc.dao;

import com.learn.ecommerce.jdbc.JDBCConnection;
import com.learn.ecommerce.model.Product;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 * DAO = "Data Access Object".
 *
 * ALL SQL for products lives in this class. Servlets never write SQL; they
 * just call  productDAO.findAll()  or  productDAO.findById(3).
 * Benefit: if the database changes, only the DAO changes.
 */
public class ProductDAO {

    /** Returns all products, ordered by id. */
    public List<Product> findAll() throws SQLException {
        String sql = "SELECT id, name, description, category, price, image FROM products ORDER BY id";
        List<Product> products = new ArrayList<>();

        // try-with-resources: conn, ps and rs are closed automatically,
        // even if an exception happens. Always close JDBC objects!
        try (Connection conn = JDBCConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            // A ResultSet is like a cursor: next() moves to the next row.
            while (rs.next()) {
                products.add(mapRow(rs));
            }
        }
        return products;
    }

    /** Returns the product, or null if no product has this id. */
    public Product findById(int id) throws SQLException {
        // The "?" is a parameter placeholder. NEVER build SQL by adding
        // strings ("... WHERE id = " + id): that allows "SQL injection".
        String sql = "SELECT id, name, description, category, price, image FROM products WHERE id = ?";

        try (Connection conn = JDBCConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);   // fill the 1st "?" (JDBC counts from 1, not 0)

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapRow(rs);
                }
                return null;
            }
        }
    }

    /** Converts the current ResultSet row into a Product object. */
    private Product mapRow(ResultSet rs) throws SQLException {
        return new Product(
                rs.getInt("id"),
                rs.getString("name"),
                rs.getString("description"),
                rs.getString("category"),
                rs.getDouble("price"),
                rs.getString("image"));
    }
}
