import java.util.Scanner;

public class Arreglos {
    public static void main(String[] args) {
        // Se declara
        int[] enteros;
        // 2. Inicializar arreglo
        enteros = new int[5];
        // 3. Declarar e inicializar
        int[] numeros = new int[2];

        //Modificar valores
        enteros[0] = 13;
        enteros[1] = 44;
        enteros[4] = 53;

        // Leer valores
        System.out.println("Valor 1 =" + enteros[0]);

        //int[] enteros =
        var Enteros = new int[] {100, 200, 300, 400};
        //Leer
        System.out.println("Valor 1: " + Enteros[0]);

        // Iterar con fo
        for (var i = 0; i < Enteros.length; i++){
            System.out.println("Valor del indice = " + i + " = "+ Enteros[i]);
        }


        // Introducir valores en arreglo
        var consola = new Scanner(System.in);
        System.out.println("Porporciona el largo del arreglo");
        var largoArreglo = Integer.parseInt(consola.nextLine());
        // Se crea el arreglo
        var eenteros = new  int[largoArreglo];
        for (var  i=0; i < largoArreglo; i++ ){
            System.out.println( "Da los enteros en ["+ i +  " ] = ");
            eenteros[i] = Integer.parseInt(consola.nextLine());
        }
        //Imprime los valores
        System.out.println("\nImpresion Arreglo ");
        for (var i=0; i < largoArreglo; i++){
            System.out.println(eenteros[i]);
        }
    }

}
