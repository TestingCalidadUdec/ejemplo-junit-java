package org.udec.racional;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class RacionalTest {

    @Test
    void sumar() throws DenominadorIncorrectoExcepcion {
        Racional r1 = new Racional(1,3);
        Racional r2 = new Racional(2, 4);
        Racional suma = r1.sumar(r2);

        assertEquals(10, suma.getNumerador());
        assertEquals(12, suma.getDenominador());
    }

    @Test
    void sumarConUnNumeradorCero() throws DenominadorIncorrectoExcepcion {
        Racional r1 = new Racional(1,2);
        Racional r2 = new Racional(0, 3);
        Racional suma = r1.sumar(r2);

        assertEquals(3, suma.getNumerador());
        assertEquals(6, suma.getDenominador());
    }

    @Test
    void sumarConDosNumeradoresCero() throws DenominadorIncorrectoExcepcion {
        Racional r1 = new Racional(0,1);
        Racional r2 = new Racional(0, 5);
        Racional suma = r1.sumar(r2);

        assertEquals(0, suma.getNumerador());
        assertEquals(5, suma.getDenominador());
    }

    @Test
    void iniciarDenominadorCero(){
        assertThrows( DenominadorIncorrectoExcepcion.class, () -> {
            new Racional( 1, 0 );
        });
    }

}