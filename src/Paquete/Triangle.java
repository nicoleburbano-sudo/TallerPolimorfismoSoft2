package Paquete;

public class Triangle extends Figure{
    private double base;
    private double altura;

    public Triangle(double base, double height) {
        this.base= base;
        this.altura= height;
    }

    @Override
    public double calculateArea() {
        return (base*altura)/2;
    }

    @Override
    public double calculatePerimeter() {
        double lado= Math.sqrt(Math.pow(base/2, 2) + Math.pow(altura, 2));
        return base + 2*lado;
    }
    
    @Override
    public String getName() {
    return "Triangulo";
    }
}
