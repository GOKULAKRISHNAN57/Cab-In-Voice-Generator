package com.chicken;

public class InvoiceGenerator {

    int pricePerKm = 10;
    int pricePerMin = 1;
    int minFare = 5;

    // method to calculate the total bill for a single ride
    public double calculateFare(double distance, int time) {

        // formula: distance * 10 + time * 1
        double totalAmount = (distance * pricePerKm) + (time * pricePerMin);

        // checking if the total is less than the minimum 5 bucks
        if (totalAmount < minFare) {
            return minFare;
        }

        return totalAmount;
    }

    // method to calculate total fare for multiple rides
    public double calculateFare(Ride[] rides) {

        double grandTotal = 0;

        // looping through the array of rides
        for (int i = 0; i < rides.length; i++) {
            Ride r = rides[i];

            // calling the other method above and adding it to total
            grandTotal = grandTotal + calculateFare(r.distance, r.time);
        }

        return grandTotal;
    }
}