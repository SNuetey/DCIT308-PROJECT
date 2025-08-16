package com.nkwa.model;

import java.time.LocalDate;
import com.nkwa.constants.Phase;

public class Expenditure {
    private String code;
    private double amount;
    private LocalDate date;
    private Phase phase;
    private String category;
    private String accountId;
    private String receiptId;

    public Expenditure(String code, double amount, LocalDate date, Phase phase, String category, String accountId, String receiptId) {
        this.code = code; this.amount = amount; this.date = date; this.phase = phase;
        this.category = category; this.accountId = accountId; this.receiptId = receiptId;
    }
    public String getCode() { return code; }
    public double getAmount() { return amount; }
    public LocalDate getDate() { return date; }
    public Phase getPhase() { return phase; }
    public String getCategory() { return category; }
    public String getAccountId() { return accountId; }
    public String getReceiptId() { return receiptId; }

    public void setAmount(double amount){ this.amount = amount; }
    public void setCategory(String c){ this.category = c; }
    public void setAccountId(String id){ this.accountId = id; }
    public void setPhase(Phase p){ this.phase = p; }

    @Override public String toString(){
        return String.format("%s | %.2f | %s | %s | %s | %s | %s",
            code, amount, date, phase, category, accountId, receiptId);
    }
}
