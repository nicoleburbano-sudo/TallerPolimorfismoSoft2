package Paquete;

public class Square extends Figure{
     private double lado;

    public Square(double side) {
        this.lado= side;
    }

    @Override
    public double calculateArea() {
        return lado*lado;
    }

    @Override
    public double calculatePerimeter() {
        return 4*lado;
    }
    
    @Override
    public String getName() {
    return "Cuadrado";
    }
}
