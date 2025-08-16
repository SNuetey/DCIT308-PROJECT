package com.nkwa.model;
public class Category {
    private String name;
    public Category(String name){ this.name = name.trim(); }
    public String getName(){ return name; }
    @Override public String toString(){ return name; }
    @Override public int hashCode(){ return name.toLowerCase().hashCode(); }
    @Override public boolean equals(Object o){
        return (o instanceof Category) && ((Category)o).name.equalsIgnoreCase(this.name);
    }
}
