public class ClaseAbstracta {
    public static void main(String[] args) {
        FiguraGeometrica figuraGeometrica = new Rectangulo();
        figuraGeometrica.dibujar();
        figuraGeometrica = new Circulo();
        figuraGeometrica.dibujar();
    }

    //Clase abstracta
    static abstract class FiguraGeometrica{
        public abstract void dibujar();
    }

    static class Rectangulo extends FiguraGeometrica{
        @Override
        public void dibujar(){
            System.out.println("Rectangulo");
        }
    }

    static class Circulo extends FiguraGeometrica{
        @Override
        public void dibujar(){
            System.out.println("Circulo");
        }
    }

}
