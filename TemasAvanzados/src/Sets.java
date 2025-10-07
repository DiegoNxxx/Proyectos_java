import java.util.TreeSet;
import java.util.Set;

public class Sets {
    public static void main(String[] args) {
        Set<String> conjunto = new TreeSet<>();
        conjunto.add("pepe");
        conjunto.add("pepe");
        conjunto.add("carlos");
        conjunto.add("victor");

        System.out.println("elementos");
        conjunto.forEach(System.out::println);

        // Eliminar elementos
        conjunto.remove("carlos");
        System.out.println("\nNuevos elementos");
        conjunto.forEach(System.out::println);
    }
}
