package dao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import model.Employee;
import util.DBConnection; 

public class EmployeeDAO {

    public EmployeeDAO() {
    }

    // --- CHỨC NĂNG NHÂN VIÊN ---
    public List<Employee> getAllEmployees() {
        List<Employee> list = new ArrayList<>();
        // Đã sửa thành bảng Employee (không có s)
        String query = "SELECT * FROM Employee";
        try (Connection conn = new DBConnection().getConnection();
             PreparedStatement ps = conn.prepareStatement(query);
             ResultSet rs = ps.executeQuery()) {
            
            while (rs.next()) {
                list.add(new Employee(
                    rs.getInt("Id"), 
                    rs.getNString("FullName"), 
                    rs.getNString("Gender"),
                    rs.getDate("BirthDate"), 
                    rs.getString("Email"), 
                    rs.getString("Phone"), 
                    rs.getNString("Position"), 
                    rs.getDouble("Salary")
                ));
            }
        } catch (Exception e) { 
            e.printStackTrace(); 
        }
        return list;
    }

    public Employee getEmployeeById(int id) {
        // Đã sửa thành bảng Employee (không có s)
        String query = "SELECT * FROM Employee WHERE Id = ?"; 
        try (Connection conn = new DBConnection().getConnection();
             PreparedStatement ps = conn.prepareStatement(query)) {
            
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new Employee(
                        rs.getInt("Id"), 
                        rs.getNString("FullName"), 
                        rs.getNString("Gender"),
                        rs.getDate("BirthDate"), 
                        rs.getString("Email"), 
                        rs.getString("Phone"), 
                        rs.getNString("Position"), 
                        rs.getDouble("Salary")
                    );
                }
            }
        } catch (Exception e) { 
            e.printStackTrace(); 
        }
        return null;
    }

    public void insertEmployee(Employee emp) {
        // Đã sửa thành bảng Employee (không có s)
        String query = "INSERT INTO Employee (FullName, Gender, BirthDate, Email, Phone, Position, Salary) VALUES (?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = new DBConnection().getConnection();
             PreparedStatement ps = conn.prepareStatement(query)) {
            
            ps.setNString(1, emp.getFullName());
            ps.setNString(2, emp.getGender());
            ps.setDate(3, emp.getBirthDate() != null ? new java.sql.Date(emp.getBirthDate().getTime()) : null);
            ps.setString(4, emp.getEmail());
            ps.setString(5, emp.getPhone());
            ps.setNString(6, emp.getPosition());
            ps.setDouble(7, emp.getSalary());
            ps.executeUpdate();
        } catch (Exception e) { 
            e.printStackTrace(); 
        }
    }

    public void updateEmployee(Employee emp) {
        // Đã sửa thành bảng Employee (không có s)
        String query = "UPDATE Employee SET FullName=?, Gender=?, BirthDate=?, Email=?, Phone=?, Position=?, Salary=? WHERE Id=?";
        try (Connection conn = new DBConnection().getConnection();
             PreparedStatement ps = conn.prepareStatement(query)) {
            
            ps.setNString(1, emp.getFullName());
            ps.setNString(2, emp.getGender());
            ps.setDate(3, emp.getBirthDate() != null ? new java.sql.Date(emp.getBirthDate().getTime()) : null);
            ps.setString(4, emp.getEmail());
            ps.setString(5, emp.getPhone());
            ps.setNString(6, emp.getPosition());
            ps.setDouble(7, emp.getSalary());
            ps.setInt(8, emp.getId());
            ps.executeUpdate();
        } catch (Exception e) { 
            e.printStackTrace(); 
        }
    }

    public void deleteEmployee(int id) {
        // Đã sửa thành bảng Employee (không có s)
        String query = "DELETE FROM Employee WHERE Id = ?";
        try (Connection conn = new DBConnection().getConnection();
             PreparedStatement ps = conn.prepareStatement(query)) {
            
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (Exception e) { 
            e.printStackTrace(); 
        }
    }
}