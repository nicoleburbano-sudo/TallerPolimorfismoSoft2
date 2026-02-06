package Paquete;

import org.junit.Test;
import static org.junit.Assert.*;

public class CircleTest {

    @Test
    public void testCalculateArea() {
        Circle c = new Circle((float)1.0);
        assertEquals(Math.PI, c.calculateArea(), 0.0001);
    }

    @Test
    public void testCalculatePerimeter() {
        Circle c = new Circle((float)1.0);
        assertEquals(2 * Math.PI, c.calculatePerimeter(), 0.0001);
    }
}