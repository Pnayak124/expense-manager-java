package model;


import java.sql.Date;

public class Expense {
    private String paidBy;
    private String product;
    private double amount;
    private String date;

    public Expense(String paidBy, String product, double amount) {
        this.paidBy = paidBy;
        this.product = product;
        this.amount = amount;
        this.date = null;
    }

    public Expense(String paidBy, String product, double amount, String date) {
        this.paidBy = paidBy;
        this.product = product;
        this.amount = amount;
        this.date = date;
    }

    public double getAmount() {
        return amount;
    }

    public String getPaidBy() {
        return paidBy;
    }

    public String getProduct() {
        return product;
    }

    public String getDate() {
        return date;
    }

}