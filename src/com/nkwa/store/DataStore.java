package com.nkwa.store;

import java.io.*;
import java.nio.file.*;
import java.util.*;
import com.nkwa.model.*;
import com.nkwa.constants.Phase;
import com.nkwa.graph.AccountGraph;
import com.nkwa.util.CsvUtils;
import com.nkwa.util.DateUtils;

public class DataStore {
    private final String expPath, accPath, catPath, recPath, graphPath;

    public final Map<String, Expenditure> byCode = new HashMap<>();
    public final Map<String, BankAccount> accounts = new HashMap<>();
    public final Set<Category> categories = new HashSet<>();
    public final Map<String, Receipt> receipts = new HashMap<>();
    public final AccountGraph graph = new AccountGraph();

    public DataStore(String expPath, String accPath, String catPath, String recPath, String graphPath){
        this.expPath = expPath; this.accPath = accPath; this.catPath = catPath; this.recPath = recPath; this.graphPath = graphPath;
    }

    public void loadAll(){
        try { loadAccounts(); } catch(Exception e){ System.err.println("Accounts load: " + e.getMessage()); }
        try { loadCategories(); } catch(Exception e){ System.err.println("Categories load: " + e.getMessage()); }
        try { loadExpenditures(); } catch(Exception e){ System.err.println("Expenditures load: " + e.getMessage()); }
        try { loadReceipts(); } catch(Exception e){ System.err.println("Receipts load: " + e.getMessage()); }
        try { loadGraph(); } catch(Exception e){ System.err.println("Graph load: " + e.getMessage()); }
    }

    public void saveAll(){
        try { saveAccounts(); } catch(Exception e){ System.err.println("Accounts save: " + e.getMessage()); }
        try { saveCategories(); } catch(Exception e){ System.err.println("Categories save: " + e.getMessage()); }
        try { saveExpenditures(); } catch(Exception e){ System.err.println("Expenditures save: " + e.getMessage()); }
        try { saveReceipts(); } catch(Exception e){ System.err.println("Receipts save: " + e.getMessage()); }
        try { saveGraph(); } catch(Exception e){ System.err.println("Graph save: " + e.getMessage()); }
    }

    // Expenditures
    private void loadExpenditures() throws IOException {
        List<String> lines = Files.readAllLines(Paths.get(expPath));
        for(int i=1;i<lines.size();i++){
            String[] c = CsvUtils.splitCsv(lines.get(i));
            if (c.length < 7) continue;
            Expenditure e = new Expenditure(
                c[0], Double.parseDouble(c[1]), DateUtils.parse(c[2]), Phase.fromString(c[3]), c[4], c[5], c[6]
            );
            byCode.put(e.getCode(), e);
            // attach to account if exists
            BankAccount acc = accounts.get(e.getAccountId());
            if (acc != null) acc.addExpenditureCode(e.getCode());
        }
    }
    public void saveExpenditures() throws IOException {
        StringBuilder sb = new StringBuilder("code,amount,date,phase,category,accountId,receiptId\n");
        for(Expenditure e: byCode.values()){
            sb.append(String.join(",", CsvUtils.escape(e.getCode()),
                String.valueOf(e.getAmount()), e.getDate().toString(), e.getPhase().name(),
                CsvUtils.escape(e.getCategory()), CsvUtils.escape(e.getAccountId()), CsvUtils.escape(e.getReceiptId()))).append("\n");
        }
        Files.write(Paths.get(expPath), sb.toString().getBytes());
    }

    // Accounts
    private void loadAccounts() throws IOException {
        List<String> lines = Files.readAllLines(Paths.get(accPath));
        for(int i=1;i<lines.size();i++){
            String[] c = CsvUtils.splitCsv(lines.get(i));
            if (c.length < 3) continue;
            BankAccount a = new BankAccount(c[0], c[1], Double.parseDouble(c[2]));
            accounts.put(a.getAccountId(), a);
        }
    }
    public void saveAccounts() throws IOException {
        StringBuilder sb = new StringBuilder("accountId,bankName,balance\n");
        for(BankAccount a: accounts.values()){
            sb.append(String.join(",", CsvUtils.escape(a.getAccountId()),
                CsvUtils.escape(a.getBankName()), String.valueOf(a.getBalance()))).append("\n");
        }
        Files.write(Paths.get(accPath), sb.toString().getBytes());
    }

    // Categories
    private void loadCategories() throws IOException {
        List<String> lines = Files.readAllLines(Paths.get(catPath));
        for(int i=1;i<lines.size();i++){
            String name = lines.get(i).trim();
            if (!name.isEmpty()) categories.add(new Category(name));
        }
    }
    public void saveCategories() throws IOException {
        StringBuilder sb = new StringBuilder("name\n");
        for(Category c: categories){
            sb.append(c.getName()).append("\n");
        }
        Files.write(Paths.get(catPath), sb.toString().getBytes());
    }

    // Receipts
    private void loadReceipts() throws IOException {
        List<String> lines = Files.readAllLines(Paths.get(recPath));
        for(int i=1;i<lines.size();i++){
            String[] c = CsvUtils.splitCsv(lines.get(i));
            if (c.length < 4) continue;
            Receipt r = new Receipt(c[0], c[1], c[2], c[3]);
            receipts.put(r.getReceiptId(), r);
        }
    }
    public void saveReceipts() throws IOException {
        StringBuilder sb = new StringBuilder("receiptId,expenditureCode,filePath,status\n");
        for(Receipt r: receipts.values()){
            sb.append(String.join(",", CsvUtils.escape(r.getReceiptId()),
                CsvUtils.escape(r.getExpenditureCode()), CsvUtils.escape(r.getFilePath()), CsvUtils.escape(r.getStatus()))).append("\n");
        }
        Files.write(Paths.get(recPath), sb.toString().getBytes());
    }

    // Graph
    private void loadGraph() throws IOException {
        List<String> lines = Files.readAllLines(Paths.get(graphPath));
        for(int i=1;i<lines.size();i++){
            String[] c = CsvUtils.splitCsv(lines.get(i));
            if (c.length < 2) continue;
            graph.addEdge(c[0], c[1]);
        }
    }
    public void saveGraph() throws IOException {
        StringBuilder sb = new StringBuilder("fromAccountId,toAccountId\n");
        for (Map.Entry<String, java.util.Set<String>> e : graph.getAdj().entrySet()){
            for (String to : e.getValue()){
                if (e.getKey().compareTo(to) <= 0) { // avoid duplicates in undirected
                    sb.append(e.getKey()).append(",").append(to).append("\n");
                }
            }
        }
        Files.write(Paths.get(graphPath), sb.toString().getBytes());
    }
}
