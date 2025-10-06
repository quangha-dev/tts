package main.java.com.shop.service;

import main.java.com.shop.model.Customer;
import main.java.com.shop.util.InputUtil;

import java.io.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class CustomerService {
    private static final String FILE_PATH = "data/customers.txt";
    private List<Customer> customers;

    public CustomerService() {
        this.customers = new ArrayList<>();
        loadFromFile();
    }

    // ===================== Lưu dữ liệu xuống file =====================
    public void saveToFile() {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(FILE_PATH))) {
            for (Customer cus : customers) {
                bw.write(cus.toString());
                bw.newLine();
            }
            System.out.println(" Da luu tru du lieu khach hang!");
        } catch (IOException e) {
            System.err.println(" Loi khi luu file: " + e.getMessage());
        }
    }

    // ===================== Đọc dữ liệu từ file =====================
    public void loadFromFile() {
        File file = new File(FILE_PATH);
        if (!file.exists()) {
            System.out.println(" File khach hang chua ton tai, tao danh sach moi.");
            return;
        }

        try (BufferedReader br = new BufferedReader(new FileReader(FILE_PATH))) {
            String line;
            while ((line = br.readLine()) != null) {
                Customer cus = Customer.fromString(line);
                if (cus != null)
                    customers.add(cus);
            }
            System.out.println("Da tai du lieu tu file khach hang thanh cong!");
        } catch (IOException e) {
            System.err.println(" Loi khi doc file: " + e.getMessage());
            customers = new ArrayList<>();
        }
    }

    // ===================== Hiển thị tất cả khách hàng =====================
    public void displayAllCustomers() {
        System.out.println("\n=== DANH SACH KHACH HANG ===");

        if (customers.isEmpty()) {
            System.out.println("Chua co khach hang nao !");
            return;
        }

        System.out.printf("%-10s %-20s %-15s %-25s %-20s %-12s %-12s %-10s %-10s%n",
                "Ma KH", "Ho ten", "SDT", "Email", "Dia chi",
                "Ngày sinh", "Loại KH", "Điểm", "Trạng thái");
        System.out.println("=".repeat(140));

        for (Customer c : customers) {
            System.out.printf("%-10s %-20s %-15s %-25s %-20s %-12s %-12s %-10d %-10s%n",
                    c.getCustomerId(),
                    c.getName(),
                    c.getPhone(),
                    c.getEmail(),
                    c.getAddress(),
                    c.getDateOfBirth(),
                    c.getCustomerType(),
                    c.getLoyaltyPoints(),
                    c.getStatus());
        }
    }

    // ===================== Thêm khách hàng =====================
    public void addCustomer() {
        System.out.println("\n=== THEM KHACH HANG MOI ===");

        String id = InputUtil.getNonEmptyString("Nhap ma khach hang: ");
        if (findCustomerById(id) != null) {
            System.out.println(" Ma khach hang da ton tai!");
            return;
        }

        String name = InputUtil.getNonEmptyString("Nhap ho ten: ");
        String phone = InputUtil.getNonEmptyString("Nhap so dien thoai: ");
        String email = InputUtil.getString("Nhap email: ");
        String address = InputUtil.getString("Nhap dia chi: ");
        LocalDate dob = InputUtil.getDate("Nhap ngay sinh (yyyy-MM-dd): ");
        String type = InputUtil.getString("Nhap loai khach hang (VIP / Thanh vien / Thuong...): ");
        int points = InputUtil.getInt("Nhap diem tich luy: ");

        System.out.println("Chon trang thai:");
        System.out.println("1. ACTIVE");
        System.out.println("2. INACTIVE");
        int choice = InputUtil.getInt("Lua chon: ");
        String status = (choice == 2) ? "INACTIVE" : "ACTIVE";

        Customer cus = new Customer(id, name, phone, email, address, dob, type, points, status);
        customers.add(cus);
        saveToFile();

        System.out.println("Da them khach hang thanh cong!");
    }

    // ===================== Sửa thông tin khách hàng =====================
    public void editCustomer() {
        System.out.println("\n=== SUA THONG TIN KHACH HANG ===");

        String id = InputUtil.getNonEmptyString("Nhap ma khach hang can sua: ");
        Customer cus = findCustomerById(id);

        if (cus == null) {
            System.out.println("Khong tim thay khach hang!");
            return;
        }

        System.out.println("Chinh sua (Enter de giu nguyen gia tri cu):");

        String name = InputUtil.getString("Ten (" + cus.getName() + "): ");
        if (!name.isEmpty())
            cus.setName(name);

        String phone = InputUtil.getString("SDT (" + cus.getPhone() + "): ");
        if (!phone.isEmpty())
            cus.setPhone(phone);

        String email = InputUtil.getString("Email (" + cus.getEmail() + "): ");
        if (!email.isEmpty())
            cus.setEmail(email);

        String address = InputUtil.getString("Dia chi (" + cus.getAddress() + "): ");
        if (!address.isEmpty())
            cus.setAddress(address);

        String dobStr = InputUtil.getString("Ngay sinh (" + cus.getDateOfBirth() + "): ");
        if (!dobStr.isEmpty()) {
            try {
                cus.setDateOfBirth(LocalDate.parse(dobStr));
            } catch (Exception e) {
                System.out.println("Ngay sinh khong hop le, giu nguyen gia tri cu.");
            }
        }

        String type = InputUtil.getString("Loai KH (" + cus.getCustomerType() + "): ");
        if (!type.isEmpty())
            cus.setCustomerType(type);

        String pointsStr = InputUtil.getString("Diem (" + cus.getLoyaltyPoints() + "): ");
        if (!pointsStr.isEmpty()) {
            try {
                cus.setLoyaltyPoints(Integer.parseInt(pointsStr));
            } catch (NumberFormatException e) {
                System.out.println("Diem khong hop le, giu nguyen gia tri cu.");
            }
        }

        System.out.println("Chon trang thai:");
        System.out.println("1. ACTIVE");
        System.out.println("2. INACTIVE");
        int choice = InputUtil.getInt("Lua chon: ");
        cus.setStatus((choice == 2) ? "INACTIVE" : "ACTIVE");

        saveToFile();
        System.out.println("Da cap nhat thong tin khach hang thanh cong!");
    }

    // ===================== Xóa khách hàng =====================
    public void deleteCustomer() {
        System.out.println("\n=== XOA KHACH HANG ===");

        String id = InputUtil.getNonEmptyString("NHap MA KHACH HANG CAN XOA: ");
        Customer cus = findCustomerById(id);

        if (cus == null) {
            System.out.println("Khong tim thay ma khach hang!");
            return;
        }

        System.out.println("Thong tin khach hang da bi xoa:");
        System.out.println(cus);

        if (InputUtil.getBoolean("Ban co chac chan muon xoa khach hang nay khong?")) {
            customers.remove(cus);
            saveToFile();
            System.out.println(" Da xoa khach hang thanh cong!");
        } else {
            System.out.println(" Huy thao tac xoa.");
        }
    }

    // ===================== Tìm khách hàng theo ID =====================
    public Customer findCustomerById(String id) {
        return customers.stream()
                .filter(c -> c.getCustomerId().equals(id))
                .findFirst()
                .orElse(null);
    }
}
