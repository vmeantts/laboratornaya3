package geometry2d;

import exceptions.InvalidFigureParameterException;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class RectangleTest {

    private static final double EPSILON = 1e-9;

    @Test
    void areaOfThreeByFourRectangleIsTwelve() {
        Rectangle rectangle = new Rectangle(3.0, 4.0);

        assertEquals(12.0, rectangle.area(), EPSILON);
    }

    @Test
    void perimeterOfThreeByFourRectangleIsFourteen() {
        Rectangle rectangle = new Rectangle(3.0, 4.0);

        assertEquals(14.0, rectangle.perimeter(), EPSILON);
    }

    @Test
    void areaOfSquareIsTwentyFive() {
        Rectangle rectangle = new Rectangle(5.0, 5.0);

        assertEquals(25.0, rectangle.area(), EPSILON);
    }

    @Test
    void perimeterOfSquareIsTwenty() {
        Rectangle rectangle = new Rectangle(5.0, 5.0);

        assertEquals(20.0, rectangle.perimeter(), EPSILON);
    }

    @Test
    void areaOfTwoBySevenRectangleIsFourteen() {
        Rectangle rectangle = new Rectangle(2.0, 7.0);

        assertEquals(14.0, rectangle.area(), EPSILON);
    }

    @Test
    void perimeterOfTwoBySevenRectangleIsEighteen() {
        Rectangle rectangle = new Rectangle(2.0, 7.0);

        assertEquals(18.0, rectangle.perimeter(), EPSILON);
    }

    @Test
    void getWidthReturnsConstructorValue() {
        Rectangle rectangle = new Rectangle(3.0, 4.0);

        assertEquals(3.0, rectangle.getWidth(), EPSILON);
    }

    @Test
    void getHeightReturnsConstructorValue() {
        Rectangle rectangle = new Rectangle(3.0, 4.0);

        assertEquals(4.0, rectangle.getHeight(), EPSILON);
    }

    @Test
    void constructorAcceptsValidParameters() {
        assertDoesNotThrow(() -> new Rectangle(3.0, 4.0));
    }

    @Test
    void toStringContainsFigureTypeAndParameters() {
        Rectangle rectangle = new Rectangle(3.0, 4.0);

        String result = rectangle.toString();

        assertTrue(result.toLowerCase().contains("rectangle"));
        assertTrue(result.contains("3.0"));
        assertTrue(result.contains("4.0"));
    }

    @Test
    void constructorRejectsZeroWidth() {
        assertThrows(
                InvalidFigureParameterException.class,
                () -> new Rectangle(0.0, 4.0)
        );
    }

    @Test
    void constructorRejectsNegativeWidth() {
        assertThrows(
                InvalidFigureParameterException.class,
                () -> new Rectangle(-3.0, 4.0)
        );
    }

    @Test
    void constructorRejectsNaNWidth() {
        assertThrows(
                InvalidFigureParameterException.class,
                () -> new Rectangle(Double.NaN, 4.0)
        );
    }

    @Test
    void constructorRejectsPositiveInfinityWidth() {
        assertThrows(
                InvalidFigureParameterException.class,
                () -> new Rectangle(Double.POSITIVE_INFINITY, 4.0)
        );
    }

    @Test
    void constructorRejectsNegativeInfinityWidth() {
        assertThrows(
                InvalidFigureParameterException.class,
                () -> new Rectangle(Double.NEGATIVE_INFINITY, 4.0)
        );
    }

    @Test
    void constructorRejectsZeroHeight() {
        assertThrows(
                InvalidFigureParameterException.class,
                () -> new Rectangle(3.0, 0.0)
        );
    }

    @Test
    void constructorRejectsNegativeHeight() {
        assertThrows(
                InvalidFigureParameterException.class,
                () -> new Rectangle(3.0, -4.0)
        );
    }

    @Test
    void constructorRejectsNaNHeight() {
        assertThrows(
                InvalidFigureParameterException.class,
                () -> new Rectangle(3.0, Double.NaN)
        );
    }

    @Test
    void constructorRejectsPositiveInfinityHeight() {
        assertThrows(
                InvalidFigureParameterException.class,
                () -> new Rectangle(3.0, Double.POSITIVE_INFINITY)
        );
    }

    @Test
    void constructorRejectsNegativeInfinityHeight() {
        assertThrows(
                InvalidFigureParameterException.class,
                () -> new Rectangle(3.0, Double.NEGATIVE_INFINITY)
        );
    }
}
