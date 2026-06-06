package com.chicken;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class InvoiceGeneratorTest {

    @Test
    public void testMultipleRidesTotal() {
        InvoiceGenerator generator = new InvoiceGenerator();

        // Creating an array with 2 rides to test UC2
        Ride[] rides = {
                new Ride(5.0, 10),  // Ride 1: 5km * 10 + 10min * 1 = 60
                new Ride(1.0, 5)    // Ride 2: 1km * 10 + 5min * 1 = 15
        };

        // Total grand total should be 60 + 15 = 75
        double result = generator.calculateFare(rides);

        assertEquals(75.0, result);
    }

    @Test
    public void testMultipleRidesWithMinimumFare() {
        InvoiceGenerator generator = new InvoiceGenerator();

        // Testing what happens if one ride is below the 5 bucks minimum
        Ride[] rides = {
                new Ride(5.0, 10),  // Ride 1: normal math = 60
                new Ride(0.1, 1)    // Ride 2: math is 2, so it should default to 5
        };

        // Total should be 60 + 5 = 65
        double result = generator.calculateFare(rides);

        assertEquals(65.0, result);
    }
}