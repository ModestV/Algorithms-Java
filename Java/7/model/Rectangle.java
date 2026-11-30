package ru.urfu.student.geometry.model;

import java.util.Locale;

public final class Rectangle extends Shape {
    private final double rotation;

    public Rectangle(double width, double height, double rotation) {
        super(width, height);
        if (!Double.isFinite(rotation) || rotation < 0 || rotation >= 360) {
            throw new IllegalArgumentException("Угол должен быть в диапазоне [0, 360)");
        }
        this.rotation = rotation;
    }

    @Override
    public ShapeType type() {
        return ShapeType.RECTANGLE;
    }

    @Override
    public String description() {
        return String.format(Locale.ROOT, "%s, поворот %.2f°", super.description(), rotation);
    }
}
