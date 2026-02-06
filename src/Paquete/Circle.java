package Paquete;

public class Circle extends Figure {
    private float radius;

    public Circle(float radius) {
        this.radius= radius;
    }

    @Override
    public double calculateArea() {
        return Math.PI*radius*radius;
    }

    @Override
    public double calculatePerimeter() {
        return 2*Math.PI*radius;
    }
    
    @Override
    public String getName() {
    return "Circulo";
    }
}
