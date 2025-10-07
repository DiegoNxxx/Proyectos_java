package prueba_aritmetica;

import aritmetica.Aritmetica;

public class PruebaAritmetica {

    public static void main(String[] args) {
        System.out.println("Ejemplo aritmetica");
        var aritmetica1 = new Aritmetica(5, 4);
        System.out.println("Atributo operando1: " + aritmetica1.getOperando1() );
        aritmetica1.setOperando1(10);
        aritmetica1.setOperando2(54);
        aritmetica1.sumar();
        aritmetica1.resta();
        System.out.println();
        // Constructor
        var aritmetica2 = new Aritmetica(7, 4);
        aritmetica2.sumar();
        aritmetica2.resta();
    }
}
