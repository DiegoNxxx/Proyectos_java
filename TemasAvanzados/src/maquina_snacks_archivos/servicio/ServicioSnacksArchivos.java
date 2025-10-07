package maquina_snacks_archivos.servicio;

import maquina_snacks_archivos.dominio.Snack;

import java.io.File;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.sql.SQLData;
import java.util.ArrayList;
import java.util.List;

public class ServicioSnacksArchivos implements IServicioSnacks{
    private final String NOMBRE_ARCHIVO = "snacks.txt";
    //Crear lista de snacks
    private List<Snack> snacks = new ArrayList<>();

    //Constructor clase
    public ServicioSnacksArchivos(){
        //Crear archivo si no existe
        var archivo = new File(NOMBRE_ARCHIVO);
        var existe = false;
        try {
            existe = archivo.exists();
            if (existe){
               this.snacks = obtenerSnacks();
            }
            else { //Crear el archivo
                var salida = new PrintWriter(new FileWriter(archivo));
                salida.close();//Guarda el archivo
                System.out.println("archivo creado");
            }
        }catch (Exception e){
            System.out.println("Error" + e.getMessage());
        }
        // si no existe, carga algunos snacks iniciales
        if (!existe){
            cargarSnacksIniciales();
        }
    }
    private void cargarSnacksIniciales(){
        this.agregarSnack(new Snack("papas", 70));
        this.agregarSnack(new Snack("Refresco", 49));
        this.agregarSnack(new Snack("sanwich",120));
    }

    private List<Snack> obtenerSnacks(){
        var snacks = new ArrayList<Snack>();
        try {
           List<String> lineas = Files.readAllLines(Paths.get(NOMBRE_ARCHIVO));
           for (String linea: lineas){
               String[] lineaSnack = linea.split(",");
               var idSnack = lineaSnack[0];
               var nombre = lineaSnack[1];
               var precio = Double.parseDouble(lineaSnack[2]);
               var snack = new Snack(nombre, precio);
               snacks.add(snack);
           }
        }catch (Exception e){
            System.out.println("Error al leer archivo " + e.getMessage());

        }
        return snacks;
    }

    @Override
    public void agregarSnack(Snack snack) {
        //agregar el nuevo snakc
        //1. Se guarda en la lista en memoria
        this.snacks.add(snack);
        //2. Guardar el nuevo snack en el archivo
        this.agregarSnackArchivo(snack);
    }

    private void agregarSnackArchivo(Snack snack){
        boolean anexar = false;
         var archivo = new File(NOMBRE_ARCHIVO);
         try {
             anexar = archivo.exists();
             var salida = new PrintWriter(new FileWriter(archivo, anexar));
             salida.println(snack.escribirSnack());
             salida.close();

         }catch (Exception e){
             System.out.println("Error " + e.getMessage());
         }
    }


    @Override
    public void mostrarSnacks() {
        System.out.println("---- Snacks en el inventario ----"   );
        var inventarioSnacks = "";
        for (var snack: this.snacks){
            inventarioSnacks += snack.toString() + "\n";
        }
        System.out.println(inventarioSnacks);
    }

    @Override
    public List<Snack> getSnacks() {
        return this.snacks;
    }
}
