package org.udec.javadocex;

/**
 * Una calculadora sencilla para sumar y sustraer
 * @author Nombre autor 1
 * @author Nombre autor 2
 * @version versión 1, 01 de enero de 2022
 * @see MyException
 */
public class MiCalculadora {
/** Double para almacenar el último resultado calculado */
private double ultimoResultado;

/** Constructor por defecto, por convención ponemos el último resultado a 0. */
public MiCalculadora() { // Codigo ...
}

/**
* Suma de dos double, puede lanzar una excepción para servir de ejemplo del curso
* @param a primero double
* @param b segundo double
* @return suma de los dos dobles en los argumentos
* @throws  MyException  puede lanzar esta excepción si....
*/
public double adicion(double a, double b) throws MyException{
   double res = a+b;
   ultimoResultado = res;
   return res;
  }

}



