import java.util.Scanner;

public class Funciones {


    static void saludarDesdeJava(String mensaje){
        System.out.println("Mensaje = "+ mensaje);
    }

    static int sumar(int a, int b){
        var resultado = a + b;
        return resultado;
    }

    static boolean esPar(int numero){
        if(numero % 2 == 0){
            return true;
        } else {
            return false;
        }
    }

    //Funcion recursiva
    static void funcionRecursiva(int numero){
        //Caso Base
        if (numero ==1)
            System.out.println(numero + "");
        else {
            //Caso recursivo
            funcionRecursiva(numero-1);
            System.out.println(numero + "");
        }
    }

    public static void main(String[] args) {
        saludarDesdeJava("Hola desde Java");

        int arg1 = 3, arg2 = 8;
        var resultado_funcion = sumar(arg1, arg2);
        System.out.println("resultado_funcion = " + resultado_funcion);

        System.out.println("proporciona un numero");
        var numero = Integer.parseInt(new Scanner(System.in).nextLine());
        System.out.println("numero par? " + esPar(numero));

        //Recursiva
        funcionRecursiva(8);
    }
}
