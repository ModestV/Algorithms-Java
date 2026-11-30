import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class Lab6Geometry {
    private enum ShapeType {
        TRIANGLE("Треугольник"),
        RECTANGLE("Прямоугольник");

        private final String title;

        ShapeType(String title) {
            this.title = title;
        }
    }

    private abstract static class Shape {
        private final double width;
        private final double height;

        Shape(double width, double height) {
            if (!Double.isFinite(width) || !Double.isFinite(height) || width <= 0 || height <= 0) {
                throw new IllegalArgumentException("Размеры должны быть конечными и положительными");
            }
            this.width = width;
            this.height = height;
        }

        abstract ShapeType type();

        final double area() {
            return switch (type()) {
                case TRIANGLE -> width >= height ? (width / 2) * height : width * (height / 2);
                case RECTANGLE -> width * height;
            };
        }

        String description() {
            return String.format(Locale.ROOT, "%.2f × %.2f", width, height);
        }
    }

    private static final class Triangle extends Shape {
        Triangle(double base, double altitude) {
            super(base, altitude);
        }

        @Override
        ShapeType type() {
            return ShapeType.TRIANGLE;
        }
    }

    private static final class Rectangle extends Shape {
        private final double rotation;

        Rectangle(double width, double height, double rotation) {
            super(width, height);
            if (!Double.isFinite(rotation) || rotation < 0 || rotation >= 360) {
                throw new IllegalArgumentException("Угол должен быть в диапазоне [0, 360)");
            }
            this.rotation = rotation;
        }

        @Override
        ShapeType type() {
            return ShapeType.RECTANGLE;
        }

        @Override
        String description() {
            return String.format(Locale.ROOT, "%s, поворот %.2f°", super.description(), rotation);
        }
    }

    private record AreaResult(ShapeType type, String description, double area)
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

    public static void main(String[] args) {
        Shape[] shapes = {
                new Triangle(8, 5),
                new Rectangle(4, 3, 45),
                new Triangle(3, 4),
                new Rectangle(5, 6, 0)
        };
        printReport(calculateResults(shapes));
    }

    private static List<AreaResult> calculateResults(Shape[] shapes) {
        List<AreaResult> results = new ArrayList<>();
        for (Shape shape : shapes) {
            results.add(new AreaResult(shape.type(), shape.description(), shape.area()));
        }
        results.sort(null);
        return results;
    }

    private static void printReport(List<AreaResult> results) {
        System.out.println("Площади фигур по возрастанию:");
        for (AreaResult result : results) {
            System.out.printf(Locale.ROOT, "%s [%s], площадь %.2f%n",
                    result.type().title, result.description(), result.area());
        }
    }
}
