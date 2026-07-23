package com.transportmanager.models;

public class MonthlySummary {
    private String month;
    private int totalTrips;
    private double totalRevenue;

    public MonthlySummary(String month, int totalTrips, double totalRevenue) {
        this.month = month;
        this.totalTrips = totalTrips;
        this.totalRevenue = totalRevenue;
    }

    public String getMonth() { return month; }
    public int getTotalTrips() { return totalTrips; }
    public double getTotalRevenue() { return totalRevenue; }
}
