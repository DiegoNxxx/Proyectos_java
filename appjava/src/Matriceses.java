public class Matriceses {
    public static void main(String[] args) {
        //Definir matriz
        //int[][] matriz = new int[2][3];
        final var Regnlones = 2;
        final var Columnas = 3;

        var matriz = new int[Regnlones][Columnas];
        // Modificar valores de matriz
        matriz[0][0] = 100;
        matriz[0][1] = 200;
        matriz[0][2] = 300;
        matriz[1][0] = 400;
        matriz[1][1] = 500;
        matriz[1][2] = 600;
        for (var ren=0; ren < Regnlones; ren++){
            for (var col=0; col < Columnas; col++){
                System.out.println("Renglon =  ["+ ren + "] Columna = [" + col +"] =" + matriz[ren][col]);
            }
        }


        // Otra manera
        var matris = new int[][]{{100, 200, 300},{400, 600, 600}};


        for (var ren=0; ren < matris.length; ren++){
            for (var col=0; col < matris[ren].length; col++){
                System.out.println("Renglon =  ["+ ren + "] Columna = [" + col +"] =" + matriz[ren][col]);
            }
        }




    }
}
