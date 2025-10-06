package main.java.com.shop.model;

import java.io.Serializable;
import java.time.LocalDate;

public class Customer implements Serializable {
    private static final long serialVersionUID = 1L;

    private String customerId; // Mã khách hàng
    private String name; // Họ tên khách hàng
    private String phone; // Số điện thoại
    private String email; // Địa chỉ email
    private String address; // Địa chỉ
    private LocalDate dateOfBirth; // Ngày sinh
    private String customerType; // Loại khách hàng (VIP, Thành viên, Thường,...)
    private int loyaltyPoints; // Điểm tích lũy
    private String status; // Trạng thái (ACTIVE, INACTIVE)

    // ===== Constructors =====
    public Customer() {
    }

    public Customer(String customerId, String name, String phone, String email, String address,
            LocalDate dateOfBirth, String customerType, int loyaltyPoints, String status) {
        this.customerId = customerId;
        this.name = name;
        this.phone = phone;
        this.email = email;
        this.address = address;
        this.dateOfBirth = dateOfBirth;
        this.customerType = customerType;
        this.loyaltyPoints = loyaltyPoints;
        this.status = status;
    }

    // ===== Getters & Setters =====
    public String getCustomerId() {
        return customerId;
    }

    public void setCustomerId(String customerId) {
        this.customerId = customerId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public LocalDate getDateOfBirth() {
        return dateOfBirth;
    }

    public void setDateOfBirth(LocalDate dateOfBirth) {
        this.dateOfBirth = dateOfBirth;
    }

    public String getCustomerType() {
        return customerType;
    }

    public void setCustomerType(String customerType) {
        this.customerType = customerType;
    }

    public int getLoyaltyPoints() {
        return loyaltyPoints;
    }

    public void setLoyaltyPoints(int loyaltyPoints) {
        this.loyaltyPoints = loyaltyPoints;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    // ===== Object methods =====
    @Override
    public String toString() {
        return customerId + "," +
                name + "," +
                phone + "," +
                email + "," +
                address + "," +
                dateOfBirth + "," +
                customerType + "," +
                loyaltyPoints + "," +
                status;
    }

    public static Customer fromString(String line) {
        String[] parts = line.split(",");
        if (parts.length != 9)
            return null;

        try {
            LocalDate dob = LocalDate.parse(parts[5].trim());
            int points = Integer.parseInt(parts[7].trim());

            return new Customer(
                    parts[0].trim(), // customerId
                    parts[1].trim(), // name
                    parts[2].trim(), // phone
                    parts[3].trim(), // email
                    parts[4].trim(), // address
                    dob, // dateOfBirth
                    parts[6].trim(), // customerType
                    points, // loyaltyPoints
                    parts[8].trim() // status
            );
        } catch (Exception e) {
            System.err.println("Loi khi doc du lieu khach hang: " + line);
            return null;
        }
    }
}
