package model;

import java.util.Date;

public class Employee {
    private int id;
    private String fullName;
    private String gender;
    private Date birthDate;
    private String email;
    private String phone;
    private String position;
    private double salary;

    // Constructor không tham số
    public Employee() {
    }

    // Constructor đầy đủ tham số (Dùng khi SELECT dữ liệu)
    public Employee(int id, String fullName, String gender, Date birthDate, String email, String phone, String position, double salary) {
        this.id = id;
        this.fullName = fullName;
        this.gender = gender;
        this.birthDate = birthDate;
        this.email = email;
        this.phone = phone;
        this.position = position;
        this.salary = salary;
    }

    // Constructor không có ID (Dùng khi INSERT nhân viên mới vì ID tự tăng)
    public Employee(String fullName, String gender, Date birthDate, String email, String phone, String position, double salary) {
        this.fullName = fullName;
        this.gender = gender;
        this.birthDate = birthDate;
        this.email = email;
        this.phone = phone;
        this.position = position;
        this.salary = salary;
    }

    // Getter và Setter
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }

    public String getGender() { return gender; }
    public void setGender(String gender) { this.gender = gender; }

    public Date getBirthDate() { return birthDate; }
    public void setBirthDate(Date birthDate) { this.birthDate = birthDate; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    public String getPosition() { return position; }
    public void setPosition(String position) { this.position = position; }

    public double getSalary() { return salary; }
    public void setSalary(double salary) { this.salary = salary; }
}