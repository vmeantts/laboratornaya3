package geometry3d;

import exceptions.InvalidFigureParameterException;
import geometry2d.Figure;

import java.io.Serializable;

public class Cylinder implements Serializable {
    private final Figure base;
    private final double height;

    public Cylinder(Figure base, double height) {
        if (base == null) {
            throw new InvalidFigureParameterException("Основание цилиндра не может быть null");
        }
        if (!Double.isFinite(height) || height <= 0.0) {
            throw new InvalidFigureParameterException("Высота цилиндра должна быть конечным положительным числом: " + height);
        }
        this.base = base;
        this.height = height;
    }

    public Figure getBase() {
        return base;
    }

    public double getHeight() {
        return height;
    }

    public double volume() {
        return base.area() * height;
    }

    @Override
    public String toString() {
        return "Cylinder{base=" + base + ", height=" + height + "}";
    }
}
