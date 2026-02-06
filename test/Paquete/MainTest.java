package Paquete;

import org.junit.Test;
import static org.junit.Assert.*;
import java.util.ArrayList;
import java.util.List;

public class MainTest {

    @Test
    public void testPolymorphism() {

        Figure f1 = new Circle((float) 1.0);
        Figure f2 = new Square(2.0);
        Figure f3 = new Triangle(4.0, 5.0);

        List<Figure> figures = new ArrayList<>();
        figures.add(f1);
        figures.add(f2);
        figures.add(f3);

        assertTrue(figures.get(0).calculateArea() > 0);
        assertTrue(figures.get(1).calculateArea() > 0);
        assertTrue(figures.get(2).calculateArea() > 0);
    }
}