package com.example.smart_e_commerce.util;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;


public class ArithmeticPrecisionTest {

    @Test
    void givenTwoDoubleValues_whenAdded_thenShouldLosePrecision() {
        double a = 2.1;
        double b = 2.3;

        assertEquals(4.4, a + b);
    }

    @Test
    void givenTwoBigDecimalValues_whenAdded_thenShouldReturnExactSum() {
        BigDecimal b1 = new BigDecimal(2.1);
        BigDecimal b2 = new BigDecimal(2.2);
        BigDecimal b3 = b1.add(b2);

        assertEquals(4.3, b3);
    }
}
