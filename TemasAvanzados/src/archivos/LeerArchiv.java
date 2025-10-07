package archivos;

import java.awt.image.BufferedImage;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.File;

public class LeerArchiv {
    public static void main(String[] args) {
        //Leer archivo
        var nombreArchivo = "mi_archivo.txt";
        var archivo = new File(nombreArchivo);
        try {
            System.out.println("contenido del archivo: ");
            //Abrir el archivo
            var entrada = new BufferedReader(new FileReader(archivo));
            // Leer linea a linea
            var linea = entrada.readLine();
            //Leer todas las lineas
            while (linea != null){
                System.out.println(linea);
                //antes de terminar el ciclo, pasa a la siguiente linea
                linea = entrada.readLine();
            }
            // cerrar archivo
            entrada.close();
        }catch (Exception e){
            System.out.println("Error al leer archivo" + e);
        }
    }
}
