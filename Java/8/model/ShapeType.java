package ru.urfu.student.geometry.model;

public enum ShapeType {
    TRIANGLE("Треугольник"),
    RECTANGLE("Прямоугольник");

    private final String title;

    ShapeType(String title) {
        this.title = title;
    }
    public String title() {
        return title;
    }
}
