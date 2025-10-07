public interface Traductor {
    // public y abstract
    void traducir();

    // Metodos con implementacion por defautl
    default void iniciarTraductor(){
        System.out.println("Iniciando traductor");
    }

    class Ingles implements Traductor{
        @Override
        public void traducir(){
            System.out.println("Traduce a ingles");
        }
    }

    class PruebaTraductor{
        public static void main(String[] args) {
            Traductor ingles = new Ingles();
            ingles.traducir();
        }
    }
}
