package com.nkwa.datastruct;

import com.nkwa.model.BankAccount;
import java.util.PriorityQueue;

public class MinHeapAccountBalance {
    private PriorityQueue<BankAccount> pq = new PriorityQueue<>((a,b) -> Double.compare(a.getBalance(), b.getBalance()));
    public void clear(){ pq.clear(); }
    public void add(BankAccount a){ pq.add(a); }
    public BankAccount peek(){ return pq.peek(); }
    public int size(){ return pq.size(); }
}
