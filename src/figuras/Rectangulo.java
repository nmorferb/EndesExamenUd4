package figuras;

//
// Clase rectangulo
//Con atributo ancho
//Con atributo alto
public class Rectangulo {

    private double ancho;
    private double alto;

    public Rectangulo(double ancho, double alto) {
        this.ancho = ancho;
        this.alto = alto;
    }

    //Metodo getAncho, devuelve el ancho del rectangulo
    public double getAncho() {
        return ancho;
    }

    //Metodo setAncho, modifica el ancho del rectangulo
    private void setAncho(double ancho) {
        this.ancho = ancho;
    }

    //Metodo getAlto, nos devuelve el alto del rectangulo
    public double getAlto() {
        return alto;
    }

    //Metodo selAlto, modifica el alto del rectangulo
    private void setAlto(double alto) {
        this.alto = alto;
    }

    //Metodo calcularArea, calcula el area del rectangulo
    public double calcularArea() {
        return ancho * alto;
    }

    //Metodo calcularPerimetro, calcula el perimetro del rectangulo
    public double calcularPerimetro() {
        return 2 * ancho + 2 * alto;
    }

    //Metodo dibujar, dibuja el rectangulo
    public void dibujar() {
        System.out.println("Dibujando rectangulo " + ancho + "x" + alto);
    }
}
