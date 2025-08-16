package com.nkwa.analysis;

import java.time.YearMonth;
import java.util.*;
import com.nkwa.model.Expenditure;
import com.nkwa.service.*;

public class FinancialAnalysis {
    private final ExpenditureService expService;
    private final BankService bankService;

    public FinancialAnalysis(ExpenditureService e, BankService b){
        this.expService = e; this.bankService = b;
    }

    // naive forecast: average of last N months
    public double forecastMonthlySpend(int months) {
        Map<YearMonth, Double> m = new HashMap<>();
        for (Expenditure e: expService.listAll()){
            YearMonth ym = YearMonth.from(e.getDate());
            m.put(ym, m.getOrDefault(ym, 0.0) + e.getAmount());
        }
        List<YearMonth> keys = new ArrayList<>(m.keySet());
        keys.sort(null);
        int count = Math.min(months, keys.size());
        if (count == 0) return 0.0;
        double sum = 0.0;
        for (int i=keys.size()-count;i<keys.size();i++) sum += m.get(keys.get(i));
        return sum / count;
    }

    // very simple affordability proxy: material spend per unit vs target price
    public String materialPriceImpact(double units, double targetUnitPrice, double materialSpendShare){
        // materialSpendShare is e.g., 0.4 meaning 40% of unit price is materials
        double avgMaterialSpendPerUnit = averageMaterialSpendPerUnit(units);
        double impliedUnitPrice = avgMaterialSpendPerUnit / Math.max(0.01, materialSpendShare);
        double gap = impliedUnitPrice - targetUnitPrice;
        if (gap <= 0) return String.format("On track: implied unit price %.2f is within target %.2f", impliedUnitPrice, targetUnitPrice);
        return String.format("Over target by %.2f per unit (implied %.2f vs target %.2f). Consider reducing material costs or increasing efficiency.", gap, impliedUnitPrice, targetUnitPrice);
    }

    private double averageMaterialSpendPerUnit(double units){
        double total = 0.0;
        int n = 0;
        for (Expenditure e: expService.listAll()){
            if (e.getCategory().toLowerCase().contains("cement") || e.getCategory().toLowerCase().contains("material")){
                total += e.getAmount(); n++;
            }
        }
        if (n==0) return 0.0;
        return (total / n) / Math.max(1.0, units);
    }
}
