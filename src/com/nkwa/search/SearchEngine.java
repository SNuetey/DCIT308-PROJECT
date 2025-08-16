package com.nkwa.search;

import java.time.LocalDate;
import java.util.*;
import com.nkwa.model.Expenditure;
import com.nkwa.service.*;

public class SearchEngine {
    private final ExpenditureService expService;
    private final BankService bankService;
    private final CategoryService catService;

    public SearchEngine(ExpenditureService e, BankService b, CategoryService c){
        this.expService = e; this.bankService = b; this.catService = c;
    }

    public List<Expenditure> byDateRange(LocalDate start, LocalDate end){
        List<Expenditure> res = new ArrayList<>();
        for (Expenditure e: expService.listAll()){
            if (!e.getDate().isBefore(start) && !e.getDate().isAfter(end)) res.add(e);
        }
        res.sort(Comparator.comparing(Expenditure::getDate));
        return res;
    }

    public List<Expenditure> byCategory(String category){
        List<Expenditure> res = new ArrayList<>();
        for (Expenditure e: expService.listAll()){
            if (e.getCategory().equalsIgnoreCase(category)) res.add(e);
        }
        res.sort(Comparator.comparing(Expenditure::getCategory, String.CASE_INSENSITIVE_ORDER));
        return res;
    }

    public List<Expenditure> byCostRange(double min, double max){
        List<Expenditure> res = new ArrayList<>();
        for (Expenditure e: expService.listAll()){
            if (e.getAmount() >= min && e.getAmount() <= max) res.add(e);
        }
        res.sort(Comparator.comparingDouble(Expenditure::getAmount));
        return res;
    }

    public List<Expenditure> byBankAccount(String accountId){
        List<Expenditure> res = new ArrayList<>();
        for (Expenditure e: expService.listAll()){
            if (e.getAccountId().equalsIgnoreCase(accountId)) res.add(e);
        }
        res.sort(Comparator.comparing(Expenditure::getDate));
        return res;
    }

    public List<Expenditure> sortByCategoryAlphabetical(){
        List<Expenditure> res = expService.listAll();
        res.sort(Comparator.comparing(Expenditure::getCategory, String.CASE_INSENSITIVE_ORDER));
        return res;
    }

    public List<Expenditure> sortByDateChronological(){
        List<Expenditure> res = expService.listAll();
        res.sort(Comparator.comparing(Expenditure::getDate));
        return res;
    }
}
