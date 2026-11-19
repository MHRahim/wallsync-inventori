package com.mycompany.buat_apk.domains.entities.products;

import java.math.BigDecimal;

public class UpdateProduct {

    private String name;
    private String image;
    private String description;
    private BigDecimal price;
    private BigDecimal buyingPrice;
    private Integer discount;
    private String unit;
    private Long category_id;

    public UpdateProduct(String name, String image, String description, Long category_id, int quantity, BigDecimal price) {
        this.name = name;
        this.image = image;
        this.description = description;
        this.category_id = category_id;
        this.price = price;
    }

    public UpdateProduct() {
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

    public void setPrice(BigDecimal price) {
        this.price = price;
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
}

