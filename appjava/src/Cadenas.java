public class Cadenas {
    public static void main(String[] args) {
        System.out.println("Manejo de cadenas de java");
        var cadena1 = "Hola";
        System.out.println("cadena1 = " + cadena1);
        var cadena2 = new String("Mundo");
        System.out.println("cadena2 =" + cadena2);
        var cadena3 = cadena1 + " " + cadena2;
        System.out.println("cadena3  " + cadena3);

        var cadena4 = """
                ola
                daso
                dsds
                
                """;
        System.out.println("cadena4 multilinea = " + cadena4);

        // obtener longitud
        var longitud = cadena1.length();
        System.out.println("longitud = " + longitud);

        // Indices de cadenas
        var primerCaracter = cadena1.charAt(0);
        System.out.println("primer caracter = " + primerCaracter);
        var ultimoCaracter = cadena1.charAt(3);
        System.out.println("ultimo caracter = " + ultimoCaracter);

        // reemplazar caracteres
        var nuevaCadena = cadena1.replace('o', 'a');
        System.out.println("nuevaCadena =" + nuevaCadena);


        // subcadenas
        var cadena5 = "Hola mundo";
        System.out.println("cadena5 =" + cadena5);

        var subCadena5 = cadena5.substring(0, 4);
        var subCadena6 = cadena5.substring(5,10);
        System.out.println("subcadena5 =" + subCadena5);
        System.out.println("subcadena6 =" + subCadena6);
    }
}
