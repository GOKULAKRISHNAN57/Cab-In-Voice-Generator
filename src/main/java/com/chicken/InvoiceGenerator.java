package com.chicken;

public class InvoiceGenerator {

    int pricePerKm = 10; 
    int pricePerMin = 1;
    int minFare = 5; 

    // method to calculate the total bill for a ride
    public double calculateFare(double distance, int time) {

        // formula: distance * 10 + time * 1
        double totalAmount = (distance * pricePerKm) + (time * pricePerMin);
        
        // checking if the total is less than the minimum 5 bucks
        if (totalAmount < minFare) {
            return minFare;
        }

        // return final calculated fare
        return totalAmount;
    }
}