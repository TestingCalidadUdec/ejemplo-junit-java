/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package org.udec.expendedor;

/**
 *
 * @author Geoffrey Hecht <ghecht@inf.udec.cl>
 */
public class Sprite extends Bebida {

     public Sprite(int serie) {
       super(serie);
    }
     
    @Override
    public String beber() {
         return "Sprite";
    }
    
}
