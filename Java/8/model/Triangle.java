package ru.urfu.student.geometry.model;

public final class Triangle extends Shape {
    public Triangle(double base, double altitude) {
        super(base, altitude);
    }

    @Override
    public ShapeType type() {
        return ShapeType.TRIANGLE;
    }
}
