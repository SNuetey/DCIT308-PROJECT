package com.nkwa.model;

import java.util.ArrayList;
import java.util.List;

public class BankAccount {
    private String accountId;
    private String bankName;
    private double balance;
    private List<String> expenditureCodes = new ArrayList<>(); // store codes

    public BankAccount(String accountId, String bankName, double balance){
        this.accountId = accountId; this.bankName = bankName; this.balance = balance;
    }
    public String getAccountId(){ return accountId; }
    public String getBankName(){ return bankName; }
    public double getBalance(){ return balance; }
    public void setBalance(double b){ this.balance = b; }
    public void addExpenditureCode(String code){ expenditureCodes.add(code); }
    public List<String> getExpenditureCodes(){ return expenditureCodes; }

    @Override public String toString(){
        return accountId + " (" + bankName + ") - Balance: " + String.format("%.2f", balance);
    }
}
