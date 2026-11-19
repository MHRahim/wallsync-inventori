package com.mycompany.buat_apk.domains.entities.stocks;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

public class DailyTransactionSummary {
    private final LocalDate day;
    private final BigDecimal moneyIn;
    private final BigDecimal moneyOut;

    public DailyTransactionSummary(LocalDate day, BigDecimal moneyIn, BigDecimal moneyOut) {
        this.day = day;
        this.moneyIn = moneyIn;
        this.moneyOut = moneyOut;
    }

    public LocalDate getDay() {
        return day;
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

    public String getDayLabel() {
        return DateTimeFormatter.ofPattern("d MMMM yyyy", Locale.of("id", "ID")).format(day);
    }
}
