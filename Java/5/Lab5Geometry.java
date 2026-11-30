import java.util.Arrays;
import java.util.Locale;
import java.util.Objects;

public class Lab5Geometry {
    private abstract static class Shape implements Comparable<Shape> {
        private final double width;
        private final double height;

        protected Shape(double width, double height) {
            if (!Double.isFinite(width) || !Double.isFinite(height) || width <= 0 || height <= 0) {
                throw new IllegalArgumentException("Размеры должны быть конечными и положительными");
            }
            this.width = width;
            this.height = height;
        }

        protected final double width() {
            return width;
        }

        protected final double height() {
            return height;
        }

        protected abstract String dimensions();

        public abstract double area();

        @Override
        public final int compareTo(Shape other) {
            return Double.compare(area(), other.area());
        }

        @Override
        public final String toString() {
            return getClass().getSimpleName() + " [" + dimensions() + "]";
        }

        @Override
        public boolean equals(Object other) {
            if (other == null || getClass() != other.getClass()) {
                return false;
            }
            Shape shape = (Shape) other;
            return Double.compare(width, shape.width) == 0
                    && Double.compare(height, shape.height) == 0;
        }

        @Override
        public int hashCode() {
            return Objects.hash(getClass(), width, height);
        }
    }

    private static final class Triangle extends Shape {
        private final double base;
        private final double altitude;

        Triangle(double base, double altitude) {
            super(base, altitude);
            this.base = base;
            this.altitude = altitude;
        }

        @Override
        protected String dimensions() {
            return String.format(Locale.ROOT, "основание %.2f, высота %.2f", base, altitude);
        }

        @Override
        public double area() {
            return base >= altitude ? (base / 2) * altitude : base * (altitude / 2);
        }
    }

    private static final class Rectangle extends Shape {
        private final double rotation;

        Rectangle(double width, double height, double rotation) {
            super(width, height);
            if (!Double.isFinite(rotation) || rotation < 0 || rotation >= 360) {
                throw new IllegalArgumentException("Угол поворота должен быть от 0 до 360°");
            }
            this.rotation = rotation;
        }

        @Override
        protected String dimensions() {
            return String.format(Locale.ROOT, "%.2f × %.2f, поворот %.2f°",
                    width(), height(), rotation);
        }

        @Override
        public double area() {
            return width() * height();
        }

        @Override
        public boolean equals(Object other) {
            return super.equals(other)
                    && Double.compare(rotation, ((Rectangle) other).rotation) == 0;
        }

        @Override
        public int hashCode() {
            return Objects.hash(super.hashCode(), rotation);
        }
    }

    public static void main(String[] args) {
        Shape[] shapes = {
                new Triangle(8, 5),
                new Rectangle(4, 3, 45),
                new Triangle(3, 4),
                new Rectangle(5, 6, 0)
        };

        System.out.println("До сортировки:");
        printShapes(shapes);
        Arrays.sort(shapes);

        System.out.println();
        System.out.println("После сортировки по площади:");
        printShapes(shapes);
    }

    private static void printShapes(Shape[] shapes) {
        for (Shape shape : shapes) {
            System.out.printf(Locale.ROOT, "%s, площадь %.2f%n", shape, shape.area());
        }
    }
}
