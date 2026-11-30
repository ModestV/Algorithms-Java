package ru.urfu.student.geometry.model;

public record AreaResult(ShapeType type, String description, double area)
        implements Comparable<AreaResult> {
    @Override
    public int compareTo(AreaResult other) {
        int byArea = Double.compare(area, other.area);
        if (byArea != 0) {
            return byArea;
        }
        int byType = type.compareTo(other.type);
        return byType != 0 ? byType : description.compareTo(other.description);
    }
}
