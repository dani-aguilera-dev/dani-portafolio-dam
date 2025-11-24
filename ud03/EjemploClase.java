package ud03;

public class EjemploClase {
   public class Circulo {
    // Atributos miembro
    double radio;
    String color;

    // Constructor por defecto
    public Circulo() {
        radio = 1.0;
        color = "rojo";
    }

    // Constructor con un parámetro: radio
    public Circulo(double r) {
        radio = r;
        color = "rojo";
    }

    // Constructor con dos parámetros: radio y color
    public Circulo(double r, String c) {
        radio = r;
        color = c;
    }

    // Método que devuelve el radio
    public double getRadio() {
        return radio;
    }

    // Método que devuelve el color
    public String getColor() {
        return color;
    }

    // Método que devuelve el área del círculo
    public double getArea() {
        return Math.PI * radio * radio;
    }
}

}
