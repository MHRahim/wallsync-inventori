package com.mycompany.buat_apk.domains.entities.stocks;

import java.math.BigDecimal;

public class CategoryTransactionSummary {
    private final String categoryName;
    private final BigDecimal moneyIn;
    private final BigDecimal moneyOut;

    public CategoryTransactionSummary(String categoryName, BigDecimal moneyIn, BigDecimal moneyOut) {
        this.categoryName = categoryName;
        this.moneyIn = moneyIn;
        this.moneyOut = moneyOut;
    }

    public String getCategoryName() {
        return categoryName;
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
