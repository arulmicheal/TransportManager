package com.transportmanager.models;

public class Trip {
    private long id;
    private long memberId;
    private String date;
    private double amount;
    private String destination;

    public Trip() {}

    public Trip(long id, long memberId, String date, double amount, String destination) {
        this.id = id;
        this.memberId = memberId;
        this.date = date;
        this.amount = amount;
        this.destination = destination;
    }

    public long getId() { return id; }
    public void setId(long id) { this.id = id; }
    public long getMemberId() { return memberId; }
    public void setMemberId(long memberId) { this.memberId = memberId; }
    public String getDate() { return date; }
    public void setDate(String date) { this.date = date; }
    public double getAmount() { return amount; }
    public void setAmount(double amount) { this.amount = amount; }
    public String getDestination() { return destination; }
    public void setDestination(String destination) { this.destination = destination; }
}
