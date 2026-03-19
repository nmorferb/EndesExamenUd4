package figuras;

public class Circulo {
    private double radio;

    public Circulo(double radio) {
        this.radio = radio;
    }

    public double calcularArea() {
        return 3.1416 * radio * radio;
    }

    public double calcularPerimetro() {
        return 2 * 3.1416 * radio;
    }

    public double getRadio() {
        return radio;
    }

    private void setRadio(double radio) {
        this.radio = radio;
    }

    public void dibujar() {
        System.out.println("Dibujando circulo de radio " + radio);
    }
}
