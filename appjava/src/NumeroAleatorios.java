import java.util.Random;

public class NumeroAleatorios {
    public static void main(String[] args) {
        System.out.println("Numero aleatorios");
        var random = new Random();

        // Numero aleatorio entre el 0 y 11
        var numeroAleatorio = random.nextInt(11);
        System.out.println("numeroAleatorio = " + numeroAleatorio);

        // Entre 1 y 10
        var numeroAleatorio2 = random.nextInt(11) + 1;
        System.out.println("numeroAleatorio = " + numeroAleatorio2);

        // entre 0.0 y 1.0
        var flotanteAleatorio = random.nextFloat();
        System.out.println("flotanteAleatorio = " + flotanteAleatorio);
    }
}
