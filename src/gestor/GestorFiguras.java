package gestor;

import figuras.Circulo;
import figuras.Rectangulo;
import figuras.Triangulo;

import java.util.ArrayList;

public class GestorFiguras {
    private ArrayList<Object> figuras;

    public GestorFiguras() {
        figuras = new ArrayList<>();
    }

    public void agregarFigura(Object figura) {
        figuras.add(figura);
    }

    public ArrayList<Object> getFiguras() {
        return figuras;
    }

    private void setFiguras(ArrayList<Object> figuras) {
        this.figuras = figuras;
    }

    public void mostrarAreas() {

        for (Object f : figuras) {

            // horrible uso de instanceof
            if (circulo(f)) {
                Circulo circulo = (Circulo) f;
                System.out.println("Area circulo: " + circulo.calcularArea());
            }

            if (rectangulo(f)) {
                Rectangulo rectangulo = (Rectangulo) f;
                System.out.println("Area rectangulo: " + rectangulo.calcularArea());
            }

            if (triangulo(f)) {
                Triangulo triangulo = (Triangulo) f;
                System.out.println("Area triangulo: " + triangulo.calcularArea());
            }
        }
    }

    private static boolean triangulo(Object f) {
        return f instanceof Triangulo;
    }

    private static boolean rectangulo(Object f) {
        return f instanceof Rectangulo;
    }

    private static boolean circulo(Object f) {
        return f instanceof Circulo;
    }

    public void mostrarPerimetros() {

        for (Object f : figuras) {

            if (circulo(f)) {
                Circulo circulo = (Circulo) f;
                System.out.println("Perimetro circulo: " + circulo.calcularPerimetro());
            }

            if (rectangulo(f)) {
                Rectangulo rectangulo = (Rectangulo) f;
                System.out.println("Perimetro rectangulo: " + rectangulo.calcularPerimetro());
            }

            if (triangulo(f)) {
                Triangulo triangulo = (Triangulo) f;
                System.out.println("Perimetro triangulo: " + triangulo.calcularPerimetro());
            }
        }
    }

    public void dibujarTodo() {

        for (Object figura : figuras) {

            if (circulo(figura)) {
                ((Circulo) figura).dibujar();
            }

            if (rectangulo(figura)) {
                ((Rectangulo) figura).dibujar();
            }

            if (triangulo(figura)) {
                ((Triangulo) figura).dibujar();
            }
        }
    }
}
