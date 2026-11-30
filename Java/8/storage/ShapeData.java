package ru.urfu.student.geometry.storage;

import ru.urfu.student.geometry.model.Rectangle;
import ru.urfu.student.geometry.model.Shape;
import ru.urfu.student.geometry.model.ShapeType;
import ru.urfu.student.geometry.model.Triangle;

public record ShapeData(ShapeType type, double width, double height, double rotation) {
    public Shape toShape() {
        if (type == null) {
            throw new IllegalArgumentException("В записи отсутствует тип фигуры");
        }
        return switch (type) {
            case TRIANGLE -> new Triangle(width, height);
            case RECTANGLE -> new Rectangle(width, height, rotation);
        };
    }
}
