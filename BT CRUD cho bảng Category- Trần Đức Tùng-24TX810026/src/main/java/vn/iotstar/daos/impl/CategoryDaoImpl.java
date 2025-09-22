package vn.iotstar.daos.impl;

import vn.iotstar.daos.CategoryDao;
import vn.iotstar.models.CategoryModel;
import vn.iotstar.configs.DBConnect;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

@SuppressWarnings("unused")
public class CategoryDaoImpl implements CategoryDao {
    @Override
    public List<CategoryModel> findAll() {
        List<CategoryModel> categories = new ArrayList<>();
        try (Connection conn = new DBConnect().getConnection();
             PreparedStatement stmt = conn.prepareStatement("SELECT * FROM Category");
             ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                categories.add(new CategoryModel(
                    rs.getInt("id"),
                    rs.getString("name"),
                    rs.getString("description"),
                    rs.getDate("createddate")
                ));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return categories;
    }

    @Override
    public CategoryModel findById(int id) {
        try (Connection conn = new DBConnect().getConnection();
             PreparedStatement stmt = conn.prepareStatement("SELECT * FROM Category WHERE id = ?")) {
            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return new CategoryModel(
                    rs.getInt("id"),
                    rs.getString("name"),
                    rs.getString("description"),
                    rs.getDate("createddate")
                );
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public void insert(CategoryModel category) {
        try (Connection conn = new DBConnect().getConnection();
             PreparedStatement stmt = conn.prepareStatement(
                 "INSERT INTO Category (name, description, createddate) VALUES (?, ?, ?)")) {
            stmt.setString(1, category.getName());
            stmt.setString(2, category.getDescription());
            stmt.setDate(3, category.getCreateddate());
            stmt.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public void update(CategoryModel category) {
        try (Connection conn = new DBConnect().getConnection();
             PreparedStatement stmt = conn.prepareStatement(
                 "UPDATE Category SET name = ?, description = ?, createddate = ? WHERE id = ?")) {
            stmt.setString(1, category.getName());
            stmt.setString(2, category.getDescription());
            stmt.setDate(3, category.getCreateddate());
            stmt.setInt(4, category.getId());
            stmt.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public void delete(int id) {
        try (Connection conn = new DBConnect().getConnection();
             PreparedStatement stmt = conn.prepareStatement("DELETE FROM Category WHERE id = ?")) {
            stmt.setInt(1, id);
            stmt.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}