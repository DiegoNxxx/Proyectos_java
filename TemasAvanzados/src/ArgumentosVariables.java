public class ArgumentosVariables {
    public static void main(String[] args) {
        variosParametros("hola", 1, 2);
    }

    static void variosParametros(String nombre, int... numeros){
        System.out.println("Nombre: " + nombre);
        imprimirNumeros(numeros);
    }

    static void imprimirNumeros(int... numeros){
        for (var i=0; i < numeros.length; i++){
            System.out.println(numeros[i]);
        }
    }
}
