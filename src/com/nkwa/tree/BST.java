package com.nkwa.tree;

public class BST<T extends Comparable<T>> {
    private class Node {
        T val; Node left, right;
        Node(T v){ val=v; }
    }
    private Node root;

    public void insert(T v){ root = insertRec(root, v); }
    private Node insertRec(Node n, T v){
        if (n==null) return new Node(v);
        int cmp = v.compareTo(n.val);
        if (cmp < 0) n.left = insertRec(n.left, v);
        else if (cmp > 0) n.right = insertRec(n.right, v);
        return n;
    }
    public boolean contains(T v){ return containsRec(root, v); }
    private boolean containsRec(Node n, T v){
        if (n==null) return false;
        int cmp = v.compareTo(n.val);
        if (cmp==0) return true;
        return cmp<0 ? containsRec(n.left, v) : containsRec(n.right, v);
    }
}
