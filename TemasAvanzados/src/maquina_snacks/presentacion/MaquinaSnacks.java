package maquina_snacks.presentacion;

import maquina_snacks.dominio.Snack;
import maquina_snacks.servicio.Snacks;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class MaquinaSnacks {
    public static void main(String[] args) {
        maquinaSnacks();
    }

    public static void maquinaSnacks(){
        var salir = false;
        var consola = new Scanner(System.in);
        //Lista de productos
        List<Snack> productos = new ArrayList<>();
        System.out.println(" Maquina Snacks");
        Snacks.mostrarSnacks();

        while (!salir){
            try {
                var opcion = mostrarMenu(consola);
               salir = ejecutarOpciones(opcion, consola, productos);
            }catch (Exception e){
                System.out.println("Error: " + e.getMessage());
            }
            finally {
                System.out.println();
            }
        }

    }

    private static int mostrarMenu(Scanner consola){
        System.out.println("""
                Menu:
                1. comprar snack
                2. mostrar ticket
                3. agregar nuevo snack
                4. salir
                Elige la opcion:\s""");
        //Lee y retorna la opcion seleccionada
        return Integer.parseInt(consola.nextLine());
    }

    private static boolean ejecutarOpciones(int opcion, Scanner consola, List<Snack> productos){

        var salir = false;
        switch (opcion){
            case 1 -> comprarSnack(consola, productos);
            case 2 -> mostrarTicket(productos);
            case 3 -> agregarSnack(consola);
            case 4 -> {
                System.out.println("regresa pronto");
                salir = true;
            }
            default -> System.out.println("opcion invalida");
        }
        return salir;
    }
    //1
    private static void comprarSnack(Scanner consola, List<Snack> productos){
        System.out.println("Que snack quieres comprar (id) ");
        var idSnack = Integer.parseInt(consola.nextLine());
        //Valida que el snack exista
        var snackEncontrado = false;
        for (var snack: Snacks.getSnacks()){
            if (idSnack == snack.getIdSnack()){
                productos.add(snack);
                System.out.println("Agregado " + snack);
                snackEncontrado = true;
            }
        }
        if (!snackEncontrado){
            System.out.println("Id de snack no encontrado= " + idSnack);
        }
    }
    //2
    private static void mostrarTicket(List<Snack> productos){
        var ticket = "---Ticket de venta---";
        var total = 0.0;
        for (var producto: productos){
            ticket += "\n\t-" + producto.getNombre() + "- $" + producto.getPrecio() ;
            total += producto.getPrecio();
        }
        ticket += "\n\tTotal = $" + total;
        System.out.println(ticket);
    }
    //3
    private static void agregarSnack(Scanner consola){
        System.out.print("Nombre del snack: ");
        var nombre = consola.nextLine();
        System.out.print("Precio del snack: ");
        var precio = Double.parseDouble(consola.nextLine());
        Snacks.agregarSnack(new Snack(nombre, precio));
        System.out.println("se agrego correctamente");
        Snacks.mostrarSnacks();
    }


}
