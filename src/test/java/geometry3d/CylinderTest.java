package geometry3d;

import exceptions.InvalidFigureParameterException;
import geometry2d.Circle;
import geometry2d.Rectangle;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CylinderTest {

    private static final double EPSILON = 1e-9;

    @Test
    void volumeWithCircleBaseAndHeightFive() {
        Circle base = new Circle(2.0);
        Cylinder cylinder = new Cylinder(base, 5.0);

        assertEquals(20.0 * Math.PI, cylinder.volume(), EPSILON);
    }

    @Test
    void volumeWithCircleBaseAndHeightTen() {
        Circle base = new Circle(3.0);
        Cylinder cylinder = new Cylinder(base, 10.0);

        assertEquals(90.0 * Math.PI, cylinder.volume(), EPSILON);
    }

    @Test
    void volumeWithRectangleBase() {
        Rectangle base = new Rectangle(3.0, 4.0);
        Cylinder cylinder = new Cylinder(base, 5.0);

        assertEquals(60.0, cylinder.volume(), EPSILON);
    }

    @Test
    void volumeWithSquareBase() {
        Rectangle base = new Rectangle(5.0, 5.0);
        Cylinder cylinder = new Cylinder(base, 2.0);

        assertEquals(50.0, cylinder.volume(), EPSILON);
    }

    @Test
    void getBaseReturnsConstructorObject() {
        Circle base = new Circle(3.0);
        Cylinder cylinder = new Cylinder(base, 5.0);

        assertSame(base, cylinder.getBase());
    }

    @Test
    void getHeightReturnsConstructorValue() {
        Cylinder cylinder = new Cylinder(
                new Circle(2.0),
                5.0
        );

        assertEquals(5.0, cylinder.getHeight(), EPSILON);
    }

    @Test
    void constructorAcceptsValidParameters() {
        assertDoesNotThrow(
                () -> new Cylinder(new Circle(2.0), 5.0)
        );
    }

    @Test
    void constructorAcceptsRectangleBase() {
        assertDoesNotThrow(
                () -> new Cylinder(new Rectangle(3.0, 4.0), 5.0)
        );
    }

    @Test
    void toStringContainsFigureTypeAndParameters() {
        Cylinder cylinder = new Cylinder(
                new Circle(2.0),
                5.0
        );

        String result = cylinder.toString();

        assertTrue(result.toLowerCase().contains("cylinder"));
        assertTrue(result.contains("5.0"));
        assertTrue(result.contains("2.0"));
    }

    @Test
    void constructorRejectsNullBase() {
        assertThrows(
                InvalidFigureParameterException.class,
                () -> new Cylinder(null, 5.0)
        );
    }

    @Test
    void constructorRejectsZeroHeight() {
        assertThrows(
                InvalidFigureParameterException.class,
                () -> new Cylinder(new Circle(2.0), 0.0)
        );
    }

    @Test
    void constructorRejectsNegativeHeight() {
        assertThrows(
                InvalidFigureParameterException.class,
                () -> new Cylinder(new Circle(2.0), -5.0)
        );
    }

    @Test
    void constructorRejectsNaNHeight() {
        assertThrows(
                InvalidFigureParameterException.class,
                () -> new Cylinder(new Circle(2.0), Double.NaN)
        );
    }

    @Test
    void constructorRejectsPositiveInfinityHeight() {
        assertThrows(
                InvalidFigureParameterException.class,
                () -> new Cylinder(
                        new Circle(2.0),
                        Double.POSITIVE_INFINITY
                )
        );
    }

    @Test
    void constructorRejectsNegativeInfinityHeight() {
        assertThrows(
                InvalidFigureParameterException.class,
                () -> new Cylinder(
                        new Circle(2.0),
                        Double.NEGATIVE_INFINITY
                )
        );
    }
}
