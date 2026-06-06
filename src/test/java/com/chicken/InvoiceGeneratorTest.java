package com.chicken;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class InvoiceGeneratorTest {

    //
    @Test
    public void testNormalFareCalculation() {
        InvoiceGenerator generator = new InvoiceGenerator();

        double result = generator.calculateFare(5.0, 10);

        assertEquals(60.0, result);
    }

    @Test
    public void testMinimumFare() {
        InvoiceGenerator generator = new InvoiceGenerator();

        double result = generator.calculateFare(0.1, 1);

        assertEquals(5.0, result);
    }
}