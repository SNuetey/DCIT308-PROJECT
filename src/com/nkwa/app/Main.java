package com.nkwa.app;

import com.nkwa.menu.Menu;
import com.nkwa.store.DataStore;
import com.nkwa.service.*;
import com.nkwa.search.SearchEngine;
import com.nkwa.analysis.FinancialAnalysis;

public class Main {
    public static void main(String[] args) {
        // Initialize services and datastore
        DataStore store = new DataStore("data/expenditures.txt", "data/accounts.txt", "data/categories.txt", "data/receipts.txt", "data/account_graph.txt");
        ExpenditureService expService = new ExpenditureService(store);
        CategoryService catService = new CategoryService(store);
        BankService bankService = new BankService(store);
        SearchEngine search = new SearchEngine(expService, bankService, catService);
        ReportService reports = new ReportService(expService, bankService, catService, search);
        FinancialAnalysis analysis = new FinancialAnalysis(expService, bankService);

        // Load existing data
        store.loadAll();

        // Launch menu
        new Menu(expService, catService, bankService, search, reports, analysis, store).start();
    }
}
