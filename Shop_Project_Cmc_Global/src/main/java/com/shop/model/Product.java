package main.java.com.shop.model;

import java.io.Serializable;
import java.time.LocalDate;

public class Product implements Serializable {
    private static final long serialVersionUID = 1L;

    private String productId; // Mã sản phẩm
    private String productName; // Tên sản phẩm
    private String category; // Loại sản phẩm
    private String brand; // Thương hiệu
    private double importPrice; // Giá nhập
    private double salePrice; // Giá bán
    private int stockQuantity; // Số lượng tồn
    private String description; // Mô tả
    private String status; // Trạng thái (vd: ACTIVE, INACTIVE, OUT_OF_STOCK)

    public Product() {
    }

    public Product(String productId, String productName, String category, String brand, double importPrice,
            double salePrice, int stockQuantity, String description, String status) {
        this.productId = productId;
        this.productName = productName;
        this.category = category;
        this.brand = brand;
        this.importPrice = importPrice;
        this.salePrice = salePrice;
        this.stockQuantity = stockQuantity;
        this.description = description;
        this.status = status;
    }

    public String getProductId() {
        return productId;
    }

    public void setProductId(String productId) {
        this.productId = productId;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public double getImportPrice() {
        return importPrice;
    }

    public void setImportPrice(double importPrice) {
        this.importPrice = importPrice;
    }

    public double getSalePrice() {
        return salePrice;
    }

    public void setSalePrice(double salePrice) {
        this.salePrice = salePrice;
    }

    public int getStockQuantity() {
        return stockQuantity;
    }

    public void setStockQuantity(int stockQuantity) {
        this.stockQuantity = stockQuantity;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return productId + "," + productName + "," + category + "," + brand + "," + importPrice + "," + salePrice + ","
                + stockQuantity + "," + description + "," + status;
    }

    public static Product fromString(String line) {
        String[] parts = line.split(",");
        if (parts.length != 9)
            return null;
        try {
            return new Product(
                    parts[0],
                    parts[1],
                    parts[2],
                    parts[3],
                    Double.parseDouble(parts[4]),
                    Double.parseDouble(parts[5]),
                    Integer.parseInt(parts[6]),
                    parts[7],
                    parts[8]);
        } catch (Exception e) {
            return null;
        }
    }

}
