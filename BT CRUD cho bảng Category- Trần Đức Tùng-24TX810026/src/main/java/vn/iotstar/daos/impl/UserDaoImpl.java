package vn.iotstar.daos.impl;

import vn.iotstar.daos.UserDao;
import vn.iotstar.models.UserModel;
import vn.iotstar.configs.DBConnect;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class UserDaoImpl implements UserDao {
    @Override
    public UserModel findByUserName(String username) {
        try (Connection conn = new DBConnect().getConnection();
             PreparedStatement stmt = conn.prepareStatement("SELECT * FROM Users WHERE username = ?")) {
            stmt.setString(1, username);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return new UserModel(
                    rs.getInt("id"),
                    rs.getString("email"),
                    rs.getString("username"),
                    rs.getString("fullname"),
                    rs.getString("password"),
                    rs.getString("avatar"),
                    rs.getInt("roleid"),
                    rs.getString("phone"),
                    rs.getDate("createddate")
                );
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public boolean checkExistUsername(String username) {
        try (Connection conn = new DBConnect().getConnection();
             PreparedStatement stmt = conn.prepareStatement("SELECT COUNT(*) FROM Users WHERE username = ?")) {
            stmt.setString(1, username);
            ResultSet rs = stmt.executeQuery();
            if (rs.next() && rs.getInt(1) > 0) return true;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    @Override
    public boolean checkExistEmail(String email) {
        try (Connection conn = new DBConnect().getConnection();
             PreparedStatement stmt = conn.prepareStatement("SELECT COUNT(*) FROM Users WHERE email = ?")) {
            stmt.setString(1, email);
            ResultSet rs = stmt.executeQuery();
            if (rs.next() && rs.getInt(1) > 0) return true;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    @Override
    public boolean checkExistPhone(String phone) {
        try (Connection conn = new DBConnect().getConnection();
             PreparedStatement stmt = conn.prepareStatement("SELECT COUNT(*) FROM Users WHERE phone = ?")) {
            stmt.setString(1, phone);
            ResultSet rs = stmt.executeQuery();
            if (rs.next() && rs.getInt(1) > 0) return true;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    @Override
    public void insert(UserModel user) {
        try (Connection conn = new DBConnect().getConnection();
             PreparedStatement stmt = conn.prepareStatement(
                 "INSERT INTO Users (email, username, fullname, password, roleid, phone, createddate) VALUES (?, ?, ?, ?, ?, ?, ?)")) {
            stmt.setString(1, user.getEmail());
            stmt.setString(2, user.getUsername());
            stmt.setString(3, user.getFullname());
            stmt.setString(4, user.getPassword());
            stmt.setInt(5, user.getRoleid());
            stmt.setString(6, user.getPhone());
            stmt.setDate(7, user.getCreateddate());
            stmt.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}