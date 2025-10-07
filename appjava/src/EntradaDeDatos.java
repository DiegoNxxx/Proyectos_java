import java.util.Scanner;

public class EntradaDeDatos {
    public static void main(String[] args) {
        var consola = new Scanner(System.in); // in - input


        System.out.println("Escribe tu edad: ");
        var edad = consola.nextInt();
        System.out.println("edad =" + edad);

        // Consimir el caracter de salto de linea
        consola.nextLine();

        // Leer tipo de string
        System.out.println("Escribe tu nombre: ");
        var nombre = consola.nextLine();
        System.out.println("nombre = " + nombre);


        // Conversion de datos para no hacer lo de esa cosa de nextline
        System.out.println("Da un valor entero pa: ");
        var enteroString = consola.nextLine();
        var entero = Integer.parseInt(enteroString);
        System.out.println("entero =" + entero);

        // Tipo flotante
        System.out.println("Proporciona un valor flotante: ");
        var flotante = Float.parseFloat(consola.nextLine());
        System.out.println("flotante = " + flotante);
    }
}
