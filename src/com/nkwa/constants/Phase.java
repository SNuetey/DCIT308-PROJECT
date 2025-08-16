package com.nkwa.constants;
public enum Phase {
    CONSTRUCTION, MARKETING, SALES, OTHER;
    public static Phase fromString(String s){
        if (s == null) return OTHER;
        try { return Phase.valueOf(s.trim().toUpperCase()); }
        catch(Exception e){ return OTHER; }
    }
}
