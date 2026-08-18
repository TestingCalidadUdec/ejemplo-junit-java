package org.udec.racional;

public class Racional {
    private int numerador;
    private int denominador;

    public Racional(int numerador, int denominador) throws DenominadorIncorrectoExcepcion {
        this.setDenominador(denominador);
        this.setNumerador(numerador);
    }

    public int getNumerador() {
        return numerador;
    }

    public void setNumerador(int numerador) {
        this.numerador = numerador;
    }

    public int getDenominador() {
        return denominador;
    }

    public void setDenominador(int denominador) throws DenominadorIncorrectoExcepcion {
        if(denominador==0) throw new DenominadorIncorrectoExcepcion("El denominador no puede ser cero");
        this.denominador = denominador;
    }

    public Racional sumar(Racional r) throws DenominadorIncorrectoExcepcion {
        int num = this.numerador * r.denominador + this.denominador * r.numerador;
        int den = this.denominador * r.denominador;
        return new Racional(num, den);
    }

    @Override
    public String toString() {
        return String.format("%d/%d", this.numerador, this.denominador);
    }
}


