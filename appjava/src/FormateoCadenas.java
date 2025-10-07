public class FormateoCadenas {
    public static void main(String[] args) {
        System.out.println("Cadenas bonitas");
        var nombre = "ola";
        var edad = 38;
        var salario = 218.34;

        // String formateado
        var mensaje = String.format("Nombre: %s, Edad: %d, Salario: $%.2f", nombre, edad, salario);
        System.out.println(mensaje);


        // Formateo con bloque de texto
        mensaje = """
                %nDetalle Persona:\s
                --------------------
                
                \tNombre: %s
                \tEdad: %d años
                \tSalario: $%.2f
                """.formatted(nombre, edad, salario);
        System.out.println(mensaje);
    }
}
