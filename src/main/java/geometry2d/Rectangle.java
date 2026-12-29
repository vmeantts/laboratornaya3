package geometry2d;

import exceptions.InvalidFigureParameterException;

public class Rectangle implements Figure {
    private final double width;
    private final double height;

    public Rectangle(double width, double height) {
        if (!Double.isFinite(width) || width <= 0.0) {
            throw new InvalidFigureParameterException("Ширина прямоугольника должна быть конечным положительным числом: " + width);
        }
        if (!Double.isFinite(height) || height <= 0.0) {
            throw new InvalidFigureParameterException("Высота прямоугольника должна быть конечным положительным числом: " + height);
        }
        this.width = width;
        this.height = height;
    }

    public double getWidth() {
        return width;
    }

    public double getHeight() {
        return height;
    }

    @Override
    public double area() {
        return width * height;
    }

    @Override
    public double perimeter() {
        return 2.0 * (width + height);
    }

    @Override
    public String toString() {
        return "Rectangle{width=" + width + ", height=" + height + "}";
    }
}
