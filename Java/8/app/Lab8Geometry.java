package ru.urfu.student.geometry.app;

import java.io.IOException;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;
import ru.urfu.student.geometry.exception.AreaOutOfRangeException;
import ru.urfu.student.geometry.exception.EmptyReportException;
import ru.urfu.student.geometry.model.AreaResult;
import ru.urfu.student.geometry.model.Shape;
import ru.urfu.student.geometry.model.ShapeType;
import ru.urfu.student.geometry.service.AreaReportService;
import ru.urfu.student.geometry.storage.ShapeData;
import ru.urfu.student.geometry.storage.ShapeRepository;

public class Lab8Geometry {
    public static void main(String[] args) {
        ShapeRepository repository = new ShapeRepository(Path.of("figures.json"));
        List<ShapeData> figures;
        try {
            figures = repository.load();
        } catch (IOException | IllegalArgumentException | AreaOutOfRangeException error) {
            System.out.println("Не удалось загрузить figures.json: " + error.getMessage());
            return;
        }

        System.out.println("Загружено фигур: " + figures.size());
        try (Scanner input = new Scanner(System.in)) {
            while (true) {
                System.out.println("1 — добавить треугольник, 2 — добавить прямоугольник, "
                        + "3 — показать отчёт, 0 — выход");
                if (!input.hasNextLine()) {
                    return;
                }
                String action = input.nextLine().trim();
                if (action.equals("0")) {
                    return;
                }

                try {
                    switch (action) {
                        case "1", "2" -> {
                            ShapeType type = action.equals("1") ? ShapeType.TRIANGLE : ShapeType.RECTANGLE;
                            System.out.println(type == ShapeType.TRIANGLE
                                    ? "Введите основание и высоту:" : "Введите ширину, высоту и угол поворота:");
                            if (!input.hasNextLine()) {
                                return;
                            }
                            ShapeData figure = parseShape(type, input.nextLine());
                            List<ShapeData> updated = new ArrayList<>(figures);
                            updated.add(figure);
                            repository.save(updated);
                            figures = updated;
                            System.out.println("Фигура сохранена.");
                        }
                        case "3" -> printReport(figures);
                        default -> System.out.println("Выберите пункт от 0 до 3.");
                    }
                } catch (IOException | IllegalArgumentException | EmptyReportException
                        | AreaOutOfRangeException error) {
                    System.out.println("Ошибка: " + error.getMessage());
                }
            }
        }
    }

    private static ShapeData parseShape(ShapeType type, String line) {
        String[] values = line.trim().split("\\s+");
        int expected = type == ShapeType.TRIANGLE ? 2 : 3;
        if (values.length != expected) {
            throw new IllegalArgumentException("Ожидается чисел: " + expected);
        }

        ShapeData data = new ShapeData(type, parseNumber(values[0]), parseNumber(values[1]),
                expected == 3 ? parseNumber(values[2]) : 0);
        data.toShape().area();
        return data;
    }

    private static double parseNumber(String value) {
        return Double.parseDouble(value.replace(',', '.'));
    }

    private static void printReport(List<ShapeData> figures) throws EmptyReportException {
        Shape[] shapes = figures.stream().map(ShapeData::toShape).toArray(Shape[]::new);
        for (AreaResult result : new AreaReportService().calculate(shapes)) {
            System.out.printf(Locale.ROOT, "%s [%s], площадь %.2f%n",
                    result.type().title(), result.description(), result.area());
        }
    }
}
