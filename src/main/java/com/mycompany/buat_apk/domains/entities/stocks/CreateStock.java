package com.mycompany.buat_apk.domains.entities.stocks;

import java.math.BigDecimal;

public class CreateStock {
    private Long user_id;
    private Long productId;
    private Long customerId = null;
    private int quantity;
    private BigDecimal price = null;
    private String description;

    public CreateStock(Long user_id, Long productId, int quantity) {
        this.user_id = user_id;
        this.productId = productId;
        this.quantity = quantity;
    }

    public CreateStock() {
	}

	public Long getUserId() {
        return user_id;
    }

    public void setUserId(Long id) {
        this.user_id = id;
    }

    public Long getProductId() {
        return productId;
    }

    public void setProductId(Long productId) {
        this.productId = productId;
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

    public void setPrice(BigDecimal price) {
        this.price = price;
    }
    
    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}
