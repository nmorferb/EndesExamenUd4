package figuras;

//
//Clase Circulo
//Con atributo radio
 //
public class Circulo {
    private double radio;

    public Circulo(double radio) {
        this.radio = radio;
    }

    //Metodo calcularArea, devuelve el cálculo de area del circulo
    public double calcularArea() {
        return 3.1416 * radio * radio;
    }

    //Metodo calcularPerimetro, calcula el perimetro del circulo
    public double calcularPerimetro() {
        return 2 * 3.1416 * radio;
    }

    //Metodo getRadio, nos devuelve el radio del circulo
    public double getRadio() {
        return radio;
    }

     //Metodo setRadio, modifica el radio del circulo
    private void setRadio(double radio) {
        this.radio = radio;
    }

    //Metodo que pinta el radio del circulo
    public void dibujar() {
        System.out.println("Dibujando circulo de radio " + radio);
    }
}
