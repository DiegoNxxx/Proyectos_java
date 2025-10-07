package aritmetica;

public class Aritmetica {
    private int operando1;
    private int operando2;

    public Aritmetica(int operando1, int operando2){
        System.out.println("Constructor");
        this.operando1 = operando1;
        this.operando2 = operando2;
    }

    //Constructor vacio, sobrecarga
    public Aritmetica(){

    }
    public void sumar(){
        var resultado = operando1 + operando2;
        System.out.println("Resultado Suma = " + resultado);

    }

   public void resta(){
        var resultado = operando1 - operando2;
        System.out.println("Resultado resta = " + resultado);
    }


    public int getOperando1(){
        return this.operando1;

    }

    public void setOperando1(int operando1){
        this.operando1 = operando1;
    }

    public int getOperando2(){
        return this.operando2;
    }

    public void setOperando2(int operando2){
        this.operando2 = operando2;
    }
    public static void main(String[] args) {
        System.out.println("Ejemplo aritmetica");
        var aritmetica1 = new Aritmetica();
        aritmetica1.operando1 = 5;
        aritmetica1.operando2 = 8;
        System.out.println();
        aritmetica1.sumar();
        aritmetica1.resta();
        System.out.println();
        // Constructor
        var aritmetica2 = new Aritmetica(7, 4);
        aritmetica2.sumar();
        aritmetica2.resta();
    }
}

