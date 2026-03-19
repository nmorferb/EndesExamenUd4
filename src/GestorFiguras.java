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
            if (f instanceof Circulo) {
                Circulo circulo = (Circulo) f;
                System.out.println("Area circulo: " + circulo.calcularArea());
            }

            if (f instanceof Rectangulo) {
                Rectangulo rectangulo = (Rectangulo) f;
                System.out.println("Area rectangulo: " + rectangulo.calcularArea());
            }

            if (f instanceof Triangulo) {
                Triangulo triangulo = (Triangulo) f;
                System.out.println("Area triangulo: " + triangulo.calcularArea());
            }
        }
    }

    public void mostrarPerimetros() {

        for (Object f : figuras) {

            if (f instanceof Circulo) {
                Circulo circulo = (Circulo) f;
                System.out.println("Perimetro circulo: " + circulo.calcularPerimetro());
            }

            if (f instanceof Rectangulo) {
                Rectangulo rectangulo = (Rectangulo) f;
                System.out.println("Perimetro rectangulo: " + rectangulo.calcularPerimetro());
            }

            if (f instanceof Triangulo) {
                Triangulo triangulo = (Triangulo) f;
                System.out.println("Perimetro triangulo: " + triangulo.calcularPerimetro());
            }
        }
    }

    public void dibujarTodo() {

        for (Object figura : figuras) {

            if (figura instanceof Circulo) {
                ((Circulo) figura).dibujar();
            }

            if (figura instanceof Rectangulo) {
                ((Rectangulo) figura).dibujar();
            }

            if (figura instanceof Triangulo) {
                ((Triangulo) figura).dibujar();
            }
        }
    }
}
