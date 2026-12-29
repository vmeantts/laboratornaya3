package geometry2d;

import exceptions.InvalidFigureParameterException;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CircleTest {

    private static final double EPSILON = 1e-9;

    @Test
    void areaOfCircleWithRadiusOne() {
        Circle circle = new Circle(1.0);

        assertEquals(Math.PI, circle.area(), EPSILON);
    }

    @Test
    void areaOfCircleWithRadiusThree() {
        Circle circle = new Circle(3.0);

        assertEquals(9.0 * Math.PI, circle.area(), EPSILON);
    }

    @Test
    void perimeterOfCircleWithRadiusOne() {
        Circle circle = new Circle(1.0);

        assertEquals(2.0 * Math.PI, circle.perimeter(), EPSILON);
    }

    @Test
    void perimeterOfCircleWithRadiusThree() {
        Circle circle = new Circle(3.0);

        assertEquals(6.0 * Math.PI, circle.perimeter(), EPSILON);
    }

    @Test
    void getRadiusReturnsConstructorValue() {
        Circle circle = new Circle(5.0);

        assertEquals(5.0, circle.getRadius(), EPSILON);
    }

    @Test
    void constructorAcceptsValidRadius() {
        assertDoesNotThrow(() -> new Circle(2.5));
    }

    @Test
    void toStringContainsFigureTypeAndRadius() {
        Circle circle = new Circle(5.0);

        String result = circle.toString();

        assertTrue(result.toLowerCase().contains("circle"));
        assertTrue(result.contains("5.0"));
    }

    @Test
    void constructorRejectsZeroRadius() {
        assertThrows(
                InvalidFigureParameterException.class,
                () -> new Circle(0.0)
        );
    }

    @Test
    void constructorRejectsNegativeRadius() {
        assertThrows(
                InvalidFigureParameterException.class,
                () -> new Circle(-5.0)
        );
    }

    @Test
    void constructorRejectsNaNRadius() {
        assertThrows(
                InvalidFigureParameterException.class,
                () -> new Circle(Double.NaN)
        );
    }

    @Test
    void constructorRejectsPositiveInfinityRadius() {
        assertThrows(
                InvalidFigureParameterException.class,
                () -> new Circle(Double.POSITIVE_INFINITY)
        );
    }

    @Test
    void constructorRejectsNegativeInfinityRadius() {
        assertThrows(
                InvalidFigureParameterException.class,
                () -> new Circle(Double.NEGATIVE_INFINITY)
        );
    }
}
