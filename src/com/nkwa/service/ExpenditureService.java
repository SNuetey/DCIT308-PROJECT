package com.nkwa.service;

import java.time.LocalDate;
import java.util.*;
import com.nkwa.model.*;
import com.nkwa.constants.Phase;
import com.nkwa.store.DataStore;

public class ExpenditureService {
    private final DataStore store;

    public ExpenditureService(DataStore store){ this.store = store; }

    public boolean addExpenditure(String code, double amount, LocalDate date, Phase phase, String category, String accountId, String receiptId){
        if (store.byCode.containsKey(code)) return false;
        Expenditure e = new Expenditure(code, amount, date, phase, category, accountId, receiptId);
        store.byCode.put(code, e);
        // update account
        BankAccount acc = store.accounts.get(accountId);
        if (acc != null){
            acc.setBalance(acc.getBalance() - amount);
            acc.addExpenditureCode(code);
        }
        store.saveAll();
        return true;
    }

    public Expenditure getByCode(String code){ return store.byCode.get(code); }

    public List<Expenditure> listAll(){
        return new ArrayList<>(store.byCode.values());
    }
}
