package Paquete;

import org.junit.Test;
import static org.junit.Assert.*;

public class SquareTest {

    @Test
    public void testCalculateArea() {
        Square s = new Square(2.0);
        assertEquals(4.0, s.calculateArea(), 0.0001);
    }

    @Test
    public void testCalculatePerimeter() {
        Square s = new Square(2.0);
        assertEquals(8.0, s.calculatePerimeter(), 0.0001);
    }
}
