package persona;

public class PruebaPersona {
    public static void main(String[] args) {
        System.out.println("Creacion de clase y objetos");
        System.out.println("Variable estática = " + Persona.contadorPersonas);
        var objeto1 = new Persona("Layla", "ajota");
        objeto1.mostrarPersona();
        System.out.println("Variable estática = ," + Persona.contadorPersonas);
    }
}
