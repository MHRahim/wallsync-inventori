package com.mycompany.buat_apk.domains.entities.stocks;

import java.math.BigDecimal;
import java.sql.Date;
import java.text.NumberFormat;
import java.util.Locale;

public class Stock {
    private Long id;
    private Long productId;
    private Long customerId = null;
    private Long userId;
    private int quantity;
    private BigDecimal price = null;
    private Date createdAt;

    public Stock(Long id, Long productId, Long customerId, int quantity, BigDecimal price, Date createdAt, Long userId) {
        this.id = id;
        this.userId = userId;
        this.productId = productId;
        this.customerId = customerId;
        this.quantity = quantity;
        this.price = price;
        this.createdAt = createdAt;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getProductId() {
        return productId;
    }

    public void setProductId(Long productId) {
        this.productId = productId;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public Long getCustomerId() {
        return customerId;
    }

    public void setCustomerId(Long customerId) {
        this.customerId = customerId;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public String getRpPrice() {
        if (price == null) return "-";
        Locale localeID = Locale.of("id", "ID");
        NumberFormat rupiahFormat = NumberFormat.getCurrencyInstance(localeID);
        return rupiahFormat.format(price);
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public Date getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Date createdAt) {
        this.createdAt = createdAt;
    }
}
