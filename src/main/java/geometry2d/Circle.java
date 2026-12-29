package geometry2d;

import exceptions.InvalidFigureParameterException;

public class Circle implements Figure {
    private final double radius;

    public Circle(double radius) {
        if (!Double.isFinite(radius) || radius <= 0.0) {
            throw new InvalidFigureParameterException("Радиус круга должен быть конечным положительным числом: " + radius);
        }
        this.radius = radius;
    }

    public double getRadius() {
        return radius;
    }

    @Override
    public double area() {
        return Math.PI * radius * radius;
    }

    @Override
    public double perimeter() {
        return 2.0 * Math.PI * radius;
    }

    @Override
    public String toString() {
        return "Circle{radius=" + radius + "}";
    }
}
