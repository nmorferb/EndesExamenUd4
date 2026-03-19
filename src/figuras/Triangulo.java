package figuras;

//
//Clase Triangulo
//Con atributo base
//Con atributo altura
//Con atributo lado1
//Con atributo lado2
//Con atributo lado3
//
public class Triangulo {
    private double base;
    private double altura;
    private double lado1;
    private double lado2;
    private double lado3;

    public Triangulo(double base, double altura, double lado1, double lado2, double lado3) {
        this.base = base;
        this.altura = altura;
        this.lado1 = lado1;
        this.lado2 = lado2;
        this.lado3 = lado3;
    }

    //Metodo calcularArea, calcula el area del triangulo
    public double calcularArea() {
        return (base * altura) / 2;
    }

    //Metodo calcularPerimetro, calcula el perimetro del triangulo
    public double calcularPerimetro() {
        return lado1 + lado2 + lado3;
    }

    //Metodo dibujar, dibuja el triangulo
    public void dibujar() {
        System.out.println("Dibujando triangulo");
    }
}
