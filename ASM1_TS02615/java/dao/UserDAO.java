package dao;

import java.sql.*;
import model.User;
import util.DBConnection; // Đã sửa theo đúng vị trí thư mục util trong ảnh

public class UserDAO {

    public UserDAO() {
    }

    public User login(String user, String pass) {
        String query = "SELECT Username, Password, FullName FROM Accounts WHERE Username = ? AND Password = ?";
        try (Connection conn = new DBConnection().getConnection(); 
             PreparedStatement ps = conn.prepareStatement(query)) {
            
            ps.setString(1, user);
            ps.setString(2, pass);
            
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new User(rs.getString("Username"), rs.getString("Password"), rs.getNString("FullName"));
                }
            }
        } catch (Exception e) { 
            e.printStackTrace(); 
        }
        return null;
    }

    public boolean register(User user) {
        String query = "INSERT INTO Accounts (Username, Password, FullName) VALUES (?, ?, ?)";
        try (Connection conn = new DBConnection().getConnection();
             PreparedStatement ps = conn.prepareStatement(query)) {
            
            ps.setString(1, user.getUsername());
            ps.setString(2, user.getPassword());
            ps.setNString(3, user.getFullName());
            return ps.executeUpdate() > 0;
        } catch (Exception e) { 
            e.printStackTrace(); 
        }
        return false;
    }
}