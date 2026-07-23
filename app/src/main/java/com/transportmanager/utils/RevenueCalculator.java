package com.transportmanager.utils;

import com.transportmanager.models.Trip;
import java.util.List;

public class RevenueCalculator {
    public static double calculateTotalRevenue(List<Trip> trips) {
        double total = 0;
        for (Trip trip : trips) {
            total += trip.getAmount();
        }
        return total;
    }
}
