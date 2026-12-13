package com.mycompany.buat_apk.domains.entities.products;

import java.io.File;
import java.math.BigDecimal;
import java.util.Date;

public class ProductWithStocks {
    private Long id;
    private String name;
    private String image;
    private String description;
    private Long category_id;
    private Date created_at;
    private BigDecimal price;
    private BigDecimal buyingPrice;
    private Integer discount;
    private String unit;
    private int stocks;
    private String category_name;

    public ProductWithStocks(Long id, String name, String image, String description, Long category_id, Date created_at, BigDecimal price, int stocks, String category_name) {
        this.id = id;
        this.name = name;
        this.image = image;
        this.description = description;
        this.category_id = category_id;
        this.created_at = created_at;
        this.price = price;
        this.stocks = stocks;
        this.category_name = category_name;
    }

    public ProductWithStocks() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getImage() {
        return image;
    }

    public void setImage(String image) {
        this.image = image;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Long getCategoryId() {
        return category_id;
    }

    public void setCategoryId(Long category_id) {
        this.category_id = category_id;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public BigDecimal getEffectivePrice() {
        if (price == null) return null;
        if (discount == null || discount <= 0) return price;
        BigDecimal discountAmount = price.multiply(BigDecimal.valueOf(discount))
                .divide(BigDecimal.valueOf(100), 2, java.math.RoundingMode.HALF_UP);
        return price.subtract(discountAmount);
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public Date getCreated_at() {
        return created_at;
    }

    public void setCreated_at(Date created_at) {
        this.created_at = created_at;
    }

    public BigDecimal getBuyingPrice() {
        return buyingPrice;
    }

    public void setBuyingPrice(BigDecimal buyingPrice) {
        this.buyingPrice = buyingPrice;
    }

    public Integer getDiscount() {
        return discount;
    }

    public void setDiscount(Integer discount) {
        this.discount = discount;
    }

    public String getUnit() {
        return unit;
    }

    public void setUnit(String unit) {
        this.unit = unit;
    }

    public int getStocks() {
        return this.stocks;
    }
    
    public void setStocks(int stocks) {
        this.stocks = stocks;
    }

    public String getCategoryName() {
        return this.category_name;
    }

    public void setCategoryName(String category_name) {
        this.category_name = category_name;
    }

    public File getImageFile() {
        String rootDir = System.getProperty("user.dir");

        return new File(rootDir + 
                File.separator + "storage" +
                File.separator + "images" +
                File.separator + this.image
            );
    }
}
