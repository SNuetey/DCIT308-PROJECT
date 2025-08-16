package com.nkwa.service;

import java.util.*;
import com.nkwa.model.BankAccount;
import com.nkwa.datastruct.MinHeapAccountBalance;
import com.nkwa.store.DataStore;

public class BankService {
    private final DataStore store;
    private final MinHeapAccountBalance heap = new MinHeapAccountBalance();

    public BankService(DataStore store){ this.store = store; rebuildHeap(); }
    private void rebuildHeap(){
        heap.clear(); for (BankAccount a: store.accounts.values()) heap.add(a);
    }

    public void addOrUpdateAccount(String accountId, String bankName, double balance){
        BankAccount a = store.accounts.getOrDefault(accountId, new BankAccount(accountId, bankName, balance));
        a.setBalance(balance); store.accounts.put(accountId, a);
        rebuildHeap(); store.saveAll();
    }

    public BankAccount get(String accountId){ return store.accounts.get(accountId); }

    public Collection<BankAccount> listAccounts(){ return store.accounts.values(); }

    public void relateAccounts(String a, String b){
        store.graph.addEdge(a,b); store.saveAll();
    }

    public BankAccount lowestBalance(){
        rebuildHeap(); return heap.peek();
    }
}
