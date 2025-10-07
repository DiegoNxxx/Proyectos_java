import java.util.Scanner;
import java.util.SortedMap;

public class Matriceses_Input {
    public static void main(String[] args) {
       // introducir valores
        int renglones, columnas;
        var consola = new Scanner(System.in);
        //Definir la matriz
        System.out.println("Proporciona los renglones");
        renglones = Integer.parseInt(consola.nextLine());
        System.out.println("da las columnas");
        columnas = Integer.parseInt(consola.nextLine());
        var matriz = new  int[renglones][columnas];
        // Solicita los valores
        for (var ren =0; ren < renglones; ren++){
            for (var col =0; col < columnas; col++){
                System.out.println("valor remglon = " + ren + "columna = " + col);
                matriz[ren][col] = Integer.parseInt(consola.nextLine());
            }
        }
        //Itera los valores
        for (var ren =0; ren < renglones; ren++) {
            for (var col = 0; col < columnas; col++) {
                System.out.println("Matriz ["+ ren+ "][" + col + "] matriz = "+ matriz[ren][col] );
            }
        }

    }
}
