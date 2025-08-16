package com.nkwa.service;

import java.time.LocalDate;
import java.time.YearMonth;
import java.util.*;
import com.nkwa.model.*;
import com.nkwa.search.SearchEngine;

public class ReportService {
    private final ExpenditureService expService;
    private final BankService bankService;
    private final CategoryService catService;
    private final SearchEngine search;

    public ReportService(ExpenditureService e, BankService b, CategoryService c, SearchEngine s){
        this.expService = e; this.bankService = b; this.catService = c; this.search = s;
    }

    public double monthlyBurnRate(YearMonth ym){
        double tot = 0.0;
        for (Expenditure e: expService.listAll()){
            if (YearMonth.from(e.getDate()).equals(ym)) tot += e.getAmount();
        }
        return tot;
    }

    public Map<String, Double> spendByCategory(LocalDate start, LocalDate end){
        Map<String, Double> out = new TreeMap<>(String.CASE_INSENSITIVE_ORDER);
        for (Expenditure e: search.byDateRange(start, end)){
            out.put(e.getCategory(), out.getOrDefault(e.getCategory(), 0.0) + e.getAmount());
        }
        return out;
    }
}
