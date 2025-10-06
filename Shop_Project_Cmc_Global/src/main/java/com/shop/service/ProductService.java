package main.java.com.shop.service;

import java.io.*;
import java.util.ArrayList;
import java.util.List;
import main.java.com.shop.model.Product;
import main.java.com.shop.util.InputUtil;

public class ProductService {
    private static final String FILE_PATH = "data/products.txt";
    private List<Product> products;

    public ProductService() {
        this.products = new ArrayList<>();
        loadFromFile();
    }

    public void saveToFile() {
        try (java.io.BufferedWriter bw = new java.io.BufferedWriter(new java.io.FileWriter(FILE_PATH))) {
            for (Product pro : products) {
                bw.write(pro.toString());
                bw.newLine();
            }
            System.out.println("Da luu du lieu san pham thanh cong");
        } catch (IOException e) {
            System.err.println("Loi khi luu file: " + e.getMessage());
        }
    }

    public void loadFromFile() {
        File file = new File(FILE_PATH);
        if (!file.exists()) {
            System.out.println("File san pham chưa ton tai, tao danh sach moi.");
            return;
        }
        try (java.io.BufferedReader br = new java.io.BufferedReader(new java.io.FileReader(FILE_PATH))) {
            String line;
            while ((line = br.readLine()) != null) {
                Product pro = Product.fromString(line);
                if (pro != null)
                    products.add(pro);
            }
            System.out.println("Đa tai du lieu san pham tu file thanh cong!");
        } catch (IOException e) {
            System.err.println("Lỗi khi đọc file: " + e.getMessage());
            products = new ArrayList<>();
        }
    }

    public void displayAllProducts() {
        System.out.println("\nDANH SACH SAN PHAM:");

        if (products.isEmpty()) {
            System.out.println("Chưa co san pham nao!");
            return;
        }

        // Tiêu đề cột
        System.out.printf("%-10s %-20s %-15s %-15s %-12s %-12s %-10s %-25s %-15s%n",
                "Ma SP", "Ten SP", "Loai", "Thuong hieu", "Gia nhap",
                "Gia ban", "Ton kho", "Mo ta", "Trang thai");
        System.out.println("=".repeat(150));

        // Duyệt và in từng sản phẩm
        for (Product p : products) {
            System.out.printf("%-10s %-20s %-15s %-15s %-12.0f %-12.0f %-10d %-25s %-15s%n",
                    p.getProductId(),
                    p.getProductName(),
                    p.getCategory(),
                    p.getBrand(),
                    p.getImportPrice(),
                    p.getSalePrice(),
                    p.getStockQuantity(),
                    p.getDescription(),
                    p.getStatus());
        }
    }

    public void addProduct() {
        System.out.println("\n=== THEM SAN PHAM MOI ===");

        String productId = InputUtil.getNonEmptyString("Nhap ma san pham: ");

        if (findProductById(productId) != null) {
            System.out.println("Ma san pham da ton tai!");
            return;
        }

        String productName = InputUtil.getNonEmptyString("Nhap ten san pham: ");
        String category = InputUtil.getNonEmptyString("Nhap loai san pham: ");
        String brand = InputUtil.getNonEmptyString("Nhap thuong hieu: ");

        double importPrice;
        double salePrice;

        // Đảm bảo giá bán >= giá nhập
        while (true) {
            importPrice = InputUtil.getDouble("Nhap gia nhap: ");
            salePrice = InputUtil.getDouble("Nhap gia ban: ");
            if (salePrice >= importPrice)
                break;
            System.out.println("Gia ban phai lon hon hoac bang gia nhap!");
        }

        int stockQuantity;
        // Đảm bảo số lượng tồn > 0
        while (true) {
            stockQuantity = InputUtil.getInt("Nhap so luong ton: ");
            if (stockQuantity > 0)
                break;
            System.out.println("So luong ton phai lon hon 0!");
        }

        String description = InputUtil.getString("Nhap mo ta san pham: ");

        System.out.println("Chon trang thai san pham:");
        System.out.println("1. ACTIVE");
        System.out.println("2. INACTIVE");
        System.out.println("3. OUT_OF_STOCK");
        int choice = InputUtil.getInt("Lua chon: ");
        String status = switch (choice) {
            case 1 -> "ACTIVE";
            case 2 -> "INACTIVE";
            case 3 -> "OUT_OF_STOCK";
            default -> "ACTIVE";
        };

        Product product = new Product(productId, productName, category, brand,
                importPrice, salePrice, stockQuantity, description, status);

        products.add(product);
        saveToFile();

        System.out.println("Da them san pham thanh cong!");
    }

    public void deleteProduct() {
        System.out.println("\n=== XOA SAN PHAM ===");
        String productId = InputUtil.getNonEmptyString("Nhap ma san pham can xoa: ");

        Product product = findProductById(productId);
        if (product == null) {
            System.out.println("Khong tim thay san pham!");
            return;
        }

        System.out.println("Thong tin san pham se bi xoa:");
        System.out.println(product);

        if (InputUtil.getBoolean("Ban co chac chan muon xoa san pham nay?")) {
            products.remove(product);
            saveToFile();
            System.out.println("Da xoa san pham thanh cong!");
        } else {
            System.out.println("Huy thao tac xoa.");
        }
    }

    public Product findProductById(String productId) {
        return products.stream()
                .filter(p -> p.getProductId().equals(productId))
                .findFirst()
                .orElse(null);
    }

    public void updateProduct() {
        System.out.println("\n=== CAP NHAT SAN PHAM ===");
        String productId = InputUtil.getNonEmptyString("Nhap ma san pham can cap nhat: ");

        Product product = findProductById(productId);
        if (product == null) {
            System.out.println("Khong tim thay san pham!");
            return;
        }

        System.out.println("\n--- Thong tin hien tai ---");
        System.out.println(product);

        System.out.println("\n--- Cap nhat thong tin ---");

        // Tên sản phẩm
        String newName = InputUtil.getString("Ten san pham moi (" + product.getProductName() + "): ");
        if (!newName.isEmpty()) {
            product.setProductName(newName);
        }

        // Loại sản phẩm
        String newCategory = InputUtil.getString("Loai san pham moi (" + product.getCategory() + "): ");
        if (!newCategory.isEmpty()) {
            product.setCategory(newCategory);
        }

        // Thương hiệu
        String newBrand = InputUtil.getString("Thuong hieu moi (" + product.getBrand() + "): ");
        if (!newBrand.isEmpty()) {
            product.setBrand(newBrand);
        }

        // Giá nhập
        String newImportPriceStr = InputUtil.getString("Gia nhap moi (" + product.getImportPrice() + "): ");
        if (!newImportPriceStr.isEmpty()) {
            try {
                double newImportPrice = Double.parseDouble(newImportPriceStr);
                if (newImportPrice >= 0) {
                    product.setImportPrice(newImportPrice);
                } else {
                    System.out.println("Gia nhap phai >= 0. Giu nguyen gia cu.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Gia nhap khong hop le. Giu nguyen gia cu.");
            }
        }

        // Giá bán
        String newSalePriceStr = InputUtil.getString("Gia ban moi (" + product.getSalePrice() + "): ");
        if (!newSalePriceStr.isEmpty()) {
            try {
                double newSalePrice = Double.parseDouble(newSalePriceStr);
                if (newSalePrice >= product.getImportPrice()) {
                    product.setSalePrice(newSalePrice);
                } else {
                    System.out.println("Gia ban phai >= gia nhap! Giu nguyen gia cu.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Gia ban khong hop le. Giu nguyen gia cu.");
            }
        }

        // Số lượng tồn
        String newStockStr = InputUtil.getString("So luong ton moi (" + product.getStockQuantity() + "): ");
        if (!newStockStr.isEmpty()) {
            try {
                int newStock = Integer.parseInt(newStockStr);
                if (newStock > 0) {
                    product.setStockQuantity(newStock);
                } else {
                    System.out.println("So luong ton phai > 0. Giu nguyen gia tri cu.");
                }
            } catch (NumberFormatException e) {
                System.out.println("So luong khong hop le. Giu nguyen gia tri cu.");
            }
        }

        // Mô tả
        String newDescription = InputUtil.getString("Mo ta moi (" + product.getDescription() + "): ");
        if (!newDescription.isEmpty()) {
            product.setDescription(newDescription);
        }

        // Trạng thái
        System.out.println("Chon trang thai moi (hien tai: " + product.getStatus() + "):");
        System.out.println("1. ACTIVE");
        System.out.println("2. INACTIVE");
        System.out.println("3. OUT_OF_STOCK");
        String choice = InputUtil.getString("Lua chon (Enter đe giu nguyen): ");
        if (!choice.isEmpty()) {
            switch (choice) {
                case "1" -> product.setStatus("ACTIVE");
                case "2" -> product.setStatus("INACTIVE");
                case "3" -> product.setStatus("OUT_OF_STOCK");
                default -> System.out.println("Lua chon khong hop le. Giu nguyen trang thai cu.");
            }
        }

        // Kiểm tra điều kiện hợp lệ cuối cùng
        if (product.getSalePrice() < product.getImportPrice()) {
            System.out.println("Loi: Gia ban khong đuoc nho hon gia nhap!");
            return;
        }

        if (product.getStockQuantity() <= 0) {
            System.out.println("Loi: So luong ton phai > 0!");
            return;
        }

        saveToFile();
        System.out.println("Da cap nhat thong tin san pham thanh cong!");
    }

}
