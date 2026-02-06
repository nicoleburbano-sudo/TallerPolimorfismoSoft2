package Paquete;

import org.junit.Test;
import static org.junit.Assert.*;

public class TriangleTest {

    @Test
    public void testCalculateArea() {
        Triangle t = new Triangle(4.0, 5.0);
        assertEquals(10.0, t.calculateArea(), 0.0001);
    }

    @Test
    public void testCalculatePerimeter() {
        Triangle t = new Triangle(4.0, 5.0);

        double lado = Math.sqrt(Math.pow(4.0 / 2, 2) + Math.pow(5.0, 2));
        double perimetroEsperado = 4.0 + 2 * lado;

        assertEquals(perimetroEsperado, t.calculatePerimeter(), 0.0001);
    }
}

