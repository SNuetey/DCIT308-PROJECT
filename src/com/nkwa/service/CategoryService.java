package com.nkwa.service;
import java.util.Set;
import java.util.TreeSet;
import com.nkwa.model.Category;
import com.nkwa.store.DataStore;

public class CategoryService {
    private final DataStore store;
    public CategoryService(DataStore store){ this.store = store; }
    public boolean addCategory(String name){
        Category c = new Category(name);
        boolean added = store.categories.add(c);
        if (added) store.saveAll();
        return added;
    }
    public Set<String> listCategoriesAlphabetical(){
        TreeSet<String> t = new TreeSet<>(String.CASE_INSENSITIVE_ORDER);
        for (Category c: store.categories) t.add(c.getName());
        return t;
    }
    public boolean hasCategory(String name){
        return store.categories.contains(new Category(name));
    }
}
