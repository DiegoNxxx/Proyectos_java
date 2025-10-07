package animales;

public class Animal {
    protected void comer(){
        System.out.println("Come muchas veces al día");
    }

    protected void dormir(){
        System.out.println("Duerme muchas horas");
    }

    protected void hacerSonido(){
        System.out.println("ola");
    }
}

class Perro extends Animal {
    public void hacerSonido(){
        System.out.println("Puedo ladrar");
    }

    protected void dormir(){
        System.out.println("Duerme 15 horas al dia");
        System.out.println("Metodo definido clse padre: ");
        super.dormir();
    }
}

class Gato extends Animal {
    protected void hacerSonido(){
        System.out.println("Gato hace miau");
    }
}



class PruebaAnimal{

    //Metodo polimorfico
    static void imprimirSonido(Animal animal){
        animal.hacerSonido();
    }

    public static void main(String[] args) {
        var animal = new Perro();
        imprimirSonido(animal);
    }
}
