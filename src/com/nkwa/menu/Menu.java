package com.nkwa.menu;

import java.time.LocalDate;
import java.time.YearMonth;
import java.util.*;
import com.nkwa.constants.Phase;
import com.nkwa.model.*;
import com.nkwa.service.*;
import com.nkwa.search.SearchEngine;
import com.nkwa.analysis.FinancialAnalysis;
import com.nkwa.store.DataStore;

public class Menu {
    private final Scanner sc = new Scanner(System.in);
    private final ExpenditureService expService;
    private final CategoryService catService;
    private final BankService bankService;
    private final SearchEngine search;
    private final ReportService reports;
    private final FinancialAnalysis analysis;
    private final DataStore store;

    public Menu(ExpenditureService e, CategoryService c, BankService b, SearchEngine s, ReportService r, FinancialAnalysis a, DataStore store){
        this.expService = e; this.catService = c; this.bankService = b; this.search = s; this.reports = r; this.analysis = a; this.store = store;
    }

    public void start(){
        System.out.println("=== Nkwa Expenditure Management System ===");
        while(true){
            System.out.println("\n1) Add Expenditure  2) View/Search  3) Categories  4) Bank Overview  5) Reports  0) Exit");
            String ch = sc.nextLine().trim();
            switch (ch){
                case "1": addExpenditureFlow(); break;
                case "2": viewSearchFlow(); break;
                case "3": categoriesFlow(); break;
                case "4": bankFlow(); break;
                case "5": reportsFlow(); break;
                case "0": store.saveAll(); System.out.println("Saved. Bye!"); return;
                default: System.out.println("Invalid"); 
            }
        }
    }

    private void addExpenditureFlow(){
        try {
            System.out.print("Code: "); String code = sc.nextLine().trim();
            System.out.print("Amount: "); double amount = Double.parseDouble(sc.nextLine().trim());
            System.out.print("Date (yyyy-mm-dd): "); LocalDate date = LocalDate.parse(sc.nextLine().trim());
            System.out.print("Phase (CONSTRUCTION/MARKETING/SALES/OTHER): "); Phase phase = Phase.fromString(sc.nextLine().trim());
            System.out.print("Category: "); String category = sc.nextLine().trim();
            if (!catService.hasCategory(category)){
                System.out.println("New category. Adding to set.");
                catService.addCategory(category);
            }
            System.out.print("Bank Account ID: "); String accountId = sc.nextLine().trim();
            if (bankService.get(accountId) == null){
                System.out.print("Account not found. Enter bank name: "); String bankName = sc.nextLine().trim();
                System.out.print("Opening balance: "); double bal = Double.parseDouble(sc.nextLine().trim());
                bankService.addOrUpdateAccount(accountId, bankName, bal);
            }
            System.out.print("Receipt ID (optional): "); String receiptId = sc.nextLine().trim();
            boolean ok = expService.addExpenditure(code, amount, date, phase, category, accountId, receiptId);
            if (!ok) System.out.println("Expenditure code already exists.");
            else {
                System.out.println("Added.");
                BankAccount low = bankService.lowestBalance();
                if (low != null && low.getBalance() < 1000){
                    System.out.println("** Low balance alert: " + low.toString());
                }
            }
        } catch(Exception e){
            System.out.println("Error: " + e.getMessage());
        }
    }

    private void viewSearchFlow(){
        System.out.println("1) List all  2) By date range  3) By category  4) By cost range  5) By bank");
        String ch = sc.nextLine().trim();
        switch(ch){
            case "1":
                for (Expenditure e: expService.listAll()) System.out.println(e);
                break;
            case "2":
                System.out.print("Start (yyyy-mm-dd): "); LocalDate s = LocalDate.parse(sc.nextLine().trim());
                System.out.print("End (yyyy-mm-dd): "); LocalDate e = LocalDate.parse(sc.nextLine().trim());
                for (Expenditure x: search.byDateRange(s,e)) System.out.println(x);
                break;
            case "3":
                System.out.print("Category: "); String c = sc.nextLine().trim();
                for (Expenditure x: search.byCategory(c)) System.out.println(x);
                break;
            case "4":
                System.out.print("Min: "); double mi = Double.parseDouble(sc.nextLine().trim());
                System.out.print("Max: "); double ma = Double.parseDouble(sc.nextLine().trim());
                for (Expenditure x: search.byCostRange(mi,ma)) System.out.println(x);
                break;
            case "5":
                System.out.print("Account ID: "); String acc = sc.nextLine().trim();
                for (Expenditure x: search.byBankAccount(acc)) System.out.println(x);
                break;
            default: System.out.println("Invalid");
        }
    }

    private void categoriesFlow(){
        System.out.println("1) Add category  2) List categories (A-Z)");
        String ch = sc.nextLine().trim();
        if ("1".equals(ch)){
            System.out.print("Category name: "); String n = sc.nextLine().trim();
            boolean added = catService.addCategory(n);
            System.out.println(added ? "Added." : "Already exists.");
        } else if ("2".equals(ch)){
            for (String n: catService.listCategoriesAlphabetical()) System.out.println(n);
        }
    }

    private void bankFlow(){
        System.out.println("1) Add/Update account  2) List accounts  3) Relate accounts  4) Lowest balance  5) Graph check relation");
        String ch = sc.nextLine().trim();
        switch(ch){
            case "1":
                System.out.print("Account ID: "); String id = sc.nextLine().trim();
                System.out.print("Bank name: "); String bank = sc.nextLine().trim();
                System.out.print("Balance: "); double bal = Double.parseDouble(sc.nextLine().trim());
                bankService.addOrUpdateAccount(id, bank, bal);
                System.out.println("Saved.");
                break;
            case "2":
                for (var a: bankService.listAccounts()) System.out.println(a);
                break;
            case "3":
                System.out.print("From Account: "); String a = sc.nextLine().trim();
                System.out.print("To Account: "); String b = sc.nextLine().trim();
                bankService.relateAccounts(a,b);
                System.out.println("Linked.");
                break;
            case "4":
                var low = bankService.lowestBalance();
                System.out.println(low == null ? "No accounts." : low.toString());
                break;
            case "5":
                System.out.print("Account A: "); String aa = sc.nextLine().trim();
                System.out.print("Account B: "); String bb = sc.nextLine().trim();
                boolean related = store.graph.related(aa, bb);
                System.out.println(related ? "Accounts are related (path exists)." : "No relation found.");
                break;
            default: System.out.println("Invalid");
        }
    }

    private void reportsFlow(){
        System.out.println("1) Monthly burn  2) Spend by category  3) Forecast spend  4) Material price impact");
        String ch = sc.nextLine().trim();
        switch(ch){
            case "1":
                System.out.print("Year-Month (yyyy-mm): "); String ym = sc.nextLine().trim();
                var ymp = YearMonth.parse(ym);
                System.out.println("Burn rate: " + reports.monthlyBurnRate(ymp));
                break;
            case "2":
                System.out.print("Start (yyyy-mm-dd): "); var s = LocalDate.parse(sc.nextLine().trim());
                System.out.print("End (yyyy-mm-dd): "); var e = LocalDate.parse(sc.nextLine().trim());
                var map = reports.spendByCategory(s,e);
                for (var k: map.keySet()) System.out.println(k + " -> " + map.get(k));
                break;
            case "3":
                System.out.print("Look-back months: "); int m = Integer.parseInt(sc.nextLine().trim());
                System.out.println("Forecast next month spend: " + analysis.forecastMonthlySpend(m));
                break;
            case "4":
                System.out.print("Units planned: "); double units = Double.parseDouble(sc.nextLine().trim());
                System.out.print("Target unit price: "); double target = Double.parseDouble(sc.nextLine().trim());
                System.out.print("Material share (0-1): "); double share = Double.parseDouble(sc.nextLine().trim());
                System.out.println(analysis.materialPriceImpact(units, target, share));
                break;
            default: System.out.println("Invalid");
        }
    }
}
