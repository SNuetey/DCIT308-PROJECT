package com.nkwa.datastruct;

import com.nkwa.model.Expenditure;
import java.util.Iterator;
import java.util.NoSuchElementException;

public class LinkedListExpenditures implements Iterable<Expenditure> {
    private static class Node {
        Expenditure val; Node next;
        Node(Expenditure v){ this.val = v; }
    }
    private Node head, tail;
    private int size = 0;

    public void add(Expenditure e){
        Node n = new Node(e);
        if (head == null){ head = tail = n; } else { tail.next = n; tail = n; }
        size++;
    }
    public int size(){ return size; }
    public Expenditure findByCode(String code){
        Node cur = head;
        while (cur != null){
            if (cur.val.getCode().equalsIgnoreCase(code)) return cur.val;
            cur = cur.next;
        }
        return null;
    }
    @Override public Iterator<Expenditure> iterator(){
        return new Iterator<Expenditure>(){
            Node cur = head;
            @Override public boolean hasNext(){ return cur != null; }
            @Override public Expenditure next(){
                if (cur == null) throw new NoSuchElementException();
                Expenditure v = cur.val; cur = cur.next; return v;
            }
        };
    }
}
