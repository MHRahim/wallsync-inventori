package com.mycompany.buat_apk.domains.entities.stocks;

import java.math.BigDecimal;

public class ProductTransactionSummary {
    private final long productId;
    private final String productName;
    private final int currentStock;
    private final BigDecimal moneyIn;
    private final BigDecimal moneyOut;

    public ProductTransactionSummary(long productId, String productName, int currentStock, BigDecimal moneyIn, BigDecimal moneyOut) {
        this.productId = productId;
        this.productName = productName;
        this.currentStock = currentStock;
        this.moneyIn = moneyIn;
        this.moneyOut = moneyOut;
    }

    public long getProductId() {
        return productId;
    }

    public String getProductName() {
        return productName;
    }

    public int getCurrentStock() {
        return currentStock;
    }

    public BigDecimal getMoneyIn() {
        return moneyIn;
    }

    public BigDecimal getMoneyOut() {
        return moneyOut;
    }

    public BigDecimal getNet() {
        if (moneyIn == null || moneyOut == null) return null;
        return moneyIn.subtract(moneyOut);
    }
}
