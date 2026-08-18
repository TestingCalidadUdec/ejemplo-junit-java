package org.udec.expendedor;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Geoffrey Hecht <ghecht@inf.udec.cl>
 */
public class PagoInsuficienteException extends Exception{
    public PagoInsuficienteException(String str){
        super(str);
    }
}
