package ru.urfu.student.geometry.model;

import ru.urfu.student.geometry.exception.AreaOutOfRangeException;

import java.util.Locale;

public abstract class Shape {
    private final double width;
    private final double height;

    Shape(double width, double height) {
        if (!Double.isFinite(width) || !Double.isFinite(height) || width <= 0 || height <= 0) {
            throw new IllegalArgumentException("Размеры должны быть конечными и положительными");
        }
        this.width = width;
        this.height = height;
    }

    public abstract ShapeType type();

    public final double area() {
        double area = switch (type()) {
            case TRIANGLE -> width >= height ? (width / 2) * height : width * (height / 2);
            case RECTANGLE -> width * height;
        };
        if (!Double.isFinite(area) || area == 0) {
            throw new AreaOutOfRangeException("Площадь выходит за диапазон double: " + description());
        }
        return area;
    }

    public String description() {
        return String.format(Locale.ROOT, "%.2f × %.2f", width, height);
    }
}
