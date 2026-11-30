package ru.urfu.student.geometry.app;

import java.util.Locale;
import ru.urfu.student.geometry.exception.AreaOutOfRangeException;
import ru.urfu.student.geometry.exception.EmptyReportException;
import ru.urfu.student.geometry.model.AreaResult;
import ru.urfu.student.geometry.model.Rectangle;
import ru.urfu.student.geometry.model.Triangle;
import ru.urfu.student.geometry.service.AreaReportService;

public class Lab7Geometry {
    public static void main(String[] args) {
        AreaReportService service = new AreaReportService();

        System.out.println("Площади фигур по возрастанию:");
        runScenario(() -> {
            for (AreaResult result : service.calculate(
                    new Triangle(8, 5), new Rectangle(4, 3, 45),
                    new Triangle(3, 4), new Rectangle(5, 6, 0))) {
                System.out.printf(Locale.ROOT, "%s [%s], площадь %.2f%n",
                        result.type().title(), result.description(), result.area());
            }
        });

        System.out.println("\nПроверка обработки исключений:");
        runScenario(() -> service.calculate(new Triangle(-3, 4)));
        runScenario(() -> service.calculate(new Triangle(Double.parseDouble("три"), 4)));
        runScenario(() -> service.calculate());
        runScenario(() -> service.calculate(new Rectangle(Double.MAX_VALUE, 2, 0)));
    }

    private static void runScenario(ReportScenario scenario) {
        try {
            scenario.run();
        } catch (NumberFormatException error) {
            System.out.println("Ошибка: размер должен быть записан числом.");
        } catch (IllegalArgumentException | EmptyReportException | AreaOutOfRangeException error) {
            System.out.println("Ошибка: " + error.getMessage());
        }
    }

    @FunctionalInterface
    private interface ReportScenario {
        void run() throws EmptyReportException;
    }
}
