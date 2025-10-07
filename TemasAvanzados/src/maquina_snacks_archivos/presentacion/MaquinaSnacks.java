package maquina_snacks_archivos.presentacion;

import maquina_snacks_archivos.servicio.IServicioSnacks;
import maquina_snacks_archivos.servicio.ServicioSnacksArchivos;
import maquina_snacks_archivos.servicio.ServicioSnacksLista;
import maquina_snacks_archivos.dominio.Snack;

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
        //Crear objeto para obtener el servicio d snacks (LISTA)
        //IServicioSnacks servicioSnacks = new ServicioSnacksLista();
        IServicioSnacks servicioSnacks = new ServicioSnacksArchivos();

        //Lista de productos
        List<Snack> productos = new ArrayList<>();
        System.out.println(" Maquina Snacks");
        servicioSnacks.mostrarSnacks();

        while (!salir){
            try {
                var opcion = mostrarMenu(consola);
               salir = ejecutarOpciones(opcion, consola, productos, servicioSnacks);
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

    private static boolean ejecutarOpciones(int opcion, Scanner consola, List<Snack> productos, IServicioSnacks servicioSnacks ){

        var salir = false;
        switch (opcion){
            case 1 -> comprarSnack(consola, productos, servicioSnacks);
            case 2 -> mostrarTicket(productos);
            case 3 -> agregarSnack(consola, servicioSnacks);
            case 4 -> listarInventarioSnacks(consola, servicioSnacks );
            case 5 -> {
                System.out.println("regresa pronto");
                salir = true;
            }
            default -> System.out.println("opcion invalida");
        }
        return salir;
    }
    //1
    private static void comprarSnack(Scanner consola, List<Snack> productos, IServicioSnacks servicioSnacks){
        System.out.println("Que snack quieres comprar (id) ");
        var idSnack = Integer.parseInt(consola.nextLine());
        //Valida que el snack exista
        var snackEncontrado = false;
        for (var snack: servicioSnacks.getSnacks()){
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
    private static void agregarSnack(Scanner consola, IServicioSnacks servicioSnacks){
        System.out.print("Nombre del snack: ");
        var nombre = consola.nextLine();
        System.out.print("Precio del snack: ");
        var precio = Double.parseDouble(consola.nextLine());
        servicioSnacks.agregarSnack(new Snack(nombre, precio));
        System.out.println("se agrego correctamente");
        servicioSnacks.mostrarSnacks();
    }

    //4
    private static void listarInventarioSnacks(Scanner consola, IServicioSnacks servicioSnacks){
        servicioSnacks.mostrarSnacks();

    }
}
