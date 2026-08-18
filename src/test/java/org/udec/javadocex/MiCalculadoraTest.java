package org.udec.javadocex;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class MiCalculadoraTest {

    @Test
    void adicion() throws MyException {
        System.out.println("adicion");
        double a = 0.0;
        double b = 0.0;
        MiCalculadora instance = new MiCalculadora();
        double expResult = 0.0;
        double result = instance.adicion(a, b);
        assertEquals(expResult, result, 0);
    }

    @Test
    void adicionNoCero() throws MyException {
        System.out.println("adicion");
        double a = 5.0;
        double b = 6.0;
        MiCalculadora instance = new MiCalculadora();
        double expResult = 11.0;
        double result = instance.adicion(a, b);
        assertEquals(expResult, result, 0);
    }
}