/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package org.udec.expendedor;

/**
 * @author Geoffrey Hecht <ghecht@inf.udec.cl>
 */
abstract class Bebida {

    private int serie;

    public Bebida(int serie) {
        this.serie = serie;
    }

    public abstract String beber();

    public int getSerie() {
        return serie;
    }



}
