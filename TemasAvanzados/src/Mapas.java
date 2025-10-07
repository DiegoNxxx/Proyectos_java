import java.util.HashMap;
import java.util.Map;

public class Mapas {
    public static void main(String[] args) {
        Map<String, String> persona = new HashMap<>();
        persona.put("nombre", "Diego");
        persona.put("apeliido", "Nunes");
        persona.put("edad", "20");

        System.out.println("Valores del mapa");
        persona.entrySet().forEach(System.out::println);

        //Iterar sobre los elementos
        System.out.println("\nIterando los elemntos");
        persona.forEach((llave, valor) ->{
            System.out.println("llave = " + llave + "valor = " + valor);
        });
    }

}
