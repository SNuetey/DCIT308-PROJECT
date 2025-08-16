package com.nkwa.model;
public class Receipt {
    private String receiptId;
    private String expenditureCode;
    private String filePath;
    private String status; // e.g., QUEUED, UNDER_REVIEW, APPROVED, REJECTED

    public Receipt(String receiptId, String expenditureCode, String filePath, String status){
        this.receiptId = receiptId; this.expenditureCode = expenditureCode; this.filePath = filePath; this.status = status;
    }
    public String getReceiptId(){ return receiptId; }
    public String getExpenditureCode(){ return expenditureCode; }
    public String getFilePath(){ return filePath; }
    public String getStatus(){ return status; }
    public void setStatus(String s){ this.status = s; }
    @Override public String toString(){
        return receiptId + " -> " + expenditureCode + " [" + status + "] " + filePath;
    }
}
