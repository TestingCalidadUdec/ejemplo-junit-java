/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package org.udec.expendedor;

import java.util.ArrayList;

/**
 * @author Geoffrey Hecht <ghecht@inf.udec.cl>
 */
public class ExpendedorSimple {
    ArrayList<Sprite> sprites;
    ArrayList<Coca> cocas;

    ArrayList<Fanta> fantas;
    private static int precio = 1000;

    ArrayList<Bebida>[] depositos;
    /**
     * @param size
     */

    public ExpendedorSimple(int size) {
        sprites = new ArrayList<>();
        cocas = new ArrayList<>();
        fantas = new ArrayList<>();
        for (int i = 0; i < size; i++) {
            sprites.add(new Sprite(i));
            cocas.add(new Coca(i));
            fantas.add(new Fanta(i));
        }
    }

    public Bebida comprarBebida(int pago, int eleccion) throws NoHayBebidaException, PagoInsuficienteException {
        Bebida b = null;
        if (eleccion == 1) {
            if (!cocas.isEmpty()) {
                if (pago >= EnumBebidas.COCA.getPrecio()) {
                    b = cocas.remove(cocas.size() - 1);
                } else {
                    throw new PagoInsuficienteException("pago insuficiente");
                }
            } else {
                throw new NoHayBebidaException("No hay coca");
            }
        } else if (eleccion == 2) {
            if (!sprites.isEmpty()) {
                if (pago >= EnumBebidas.SPRITE.getPrecio()) {
                    b = sprites.remove(sprites.size() - 1);
                } else {
                    throw new PagoInsuficienteException("pago insuficiente");
                }
            } else {
                throw new NoHayBebidaException("No hay sprite");
            }
        }
        return b;
    }

}
