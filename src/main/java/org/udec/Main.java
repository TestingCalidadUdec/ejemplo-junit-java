package org.udec;

import org.udec.expendedor.ExpendedorSimple;
import org.udec.expendedor.NoHayBebidaException;
import org.udec.expendedor.PagoInsuficienteException;

public class Main {
    public static void main(String[] args) {
        ExpendedorSimple expendedorSimple = new ExpendedorSimple(3);
        try {
            expendedorSimple.comprarBebida(1000,1);
            expendedorSimple.comprarBebida(1000,1 );
            expendedorSimple.comprarBebida(1000,1);
            expendedorSimple.comprarBebida(1000,1);
        } catch (NoHayBebidaException e) {
            System.out.println("No hay bebida!");
        } catch (PagoInsuficienteException e) {
            System.out.println("Pago insuficiente!");
        }
    }
}