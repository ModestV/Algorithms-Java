package ru.urfu.student.geometry.service;

import java.util.ArrayList;
import java.util.List;
import ru.urfu.student.geometry.exception.EmptyReportException;
import ru.urfu.student.geometry.model.AreaResult;
import ru.urfu.student.geometry.model.Shape;

public class AreaReportService {
    public List<AreaResult> calculate(Shape... shapes) throws EmptyReportException {
        if (shapes.length == 0) {
            throw new EmptyReportException("Добавьте хотя бы одну фигуру для отчёта");
        }

        List<AreaResult> results = new ArrayList<>();
        for (Shape shape : shapes) {
            results.add(new AreaResult(shape.type(), shape.description(), shape.area()));
        }
        results.sort(null);
        return results;
    }
}
