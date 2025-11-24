package model;

public class Donation {
    private int id;
    private int memberId;
    private double amount;
    private double monthsCovered;
    private String date;

    public Donation(int id, int memberId, double amount, String date) {
        this.id = id;
        this.memberId = memberId;
        this.amount = amount;
        this.date = date;
    }
    
    // Updated constructor to include monthsCovered
    public Donation(int id, int memberId, double amount, double monthsCovered, String date) {
        this.id = id;
        this.memberId = memberId;
        this.amount = amount;
        this.monthsCovered = monthsCovered;
        this.date = date;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public int getMemberId() { return memberId; }
    public void setMemberId(int memberId) { this.memberId = memberId; }
    public double getAmount() { return amount; }
    public void setAmount(double amount) { this.amount = amount; }
    public double getMonthsCovered() { return monthsCovered; }
    public void setMonthsCovered(double monthsCovered) { this.monthsCovered = monthsCovered; }
    public String getDate() { return date; }
    public void setDate(String date) { this.date = date; }
}