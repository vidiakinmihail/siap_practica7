package org.example.Task3;

import java.util.Objects;

/**
 * Неизменяемая запись (record), хранящая результат одного выполненного расчёта в истории.
 * После выполнения расчёта его данные не меняются; при новом расчёте создаётся новая запись.
 *
 * Проверка возможностей наследования и интерфейсов для record в Java:
 * - Наследоваться от классов (например, extends Shape) нельзя — любая запись
 *   неявно наследуется от java.lang.Record и является final (от неё нельзя унаследоваться).
 * - Реализовывать интерфейсы можно — здесь реализован Comparable<CalculationResult>
 *   для встроенной сортировки (Collections.sort, Collections.min, Collections.max).
 */
public record CalculationResult(
        int id,
        ShapeType shapeType,
        String parameters,
        double area,
        double perimeter
) implements Comparable<CalculationResult> {

    // Компактный конструктор для проверки корректности данных при создании записи
    public CalculationResult {
        if (id <= 0) {
            throw new IllegalArgumentException("Номер расчёта должен быть больше 0");
        }
        Objects.requireNonNull(shapeType, "Тип фигуры не может быть null");
        if (parameters == null || parameters.isBlank()) {
            throw new IllegalArgumentException("Описание параметров не может быть пустым");
        }
        if (area < 0 || perimeter < 0) {
            throw new IllegalArgumentException("Площадь и периметр не могут быть отрицательными");
        }
    }

    /**
     * Фабричный метод: создаёт запись результата на основе любой фигуры Shape.
     */
    public static CalculationResult fromShape(int id, Shape shape) {
        Objects.requireNonNull(shape, "Фигура не может быть null");
        return new CalculationResult(
                id,
                shape.getType(),
                shape.getParametersDescription(),
                shape.area(),
                shape.perimeter()
        );
    }

    /**
     * Пример использования enum ShapeType в switch-выражении:
     * возвращает формулу периметра для типа фигуры из этой записи.
     */
    public String getPerimeterFormula() {
        return switch (shapeType) {
            case CIRCLE -> "P = 2 * 3.14 * r";
            case RECTANGLE -> "P = 2 * (a + b)";
        };
    }

    /**
     * Удобное строковое представление для вывода строки в истории расчётов.
     */
    public String formatLine() {
        return String.format("#%d | %s (%s) | %s | S = %.2f | P = %.2f (%s)",
                id,
                shapeType.getDisplayName(),
                shapeType.getAreaFormula(),
                parameters,
                area,
                perimeter,
                getPerimeterFormula());
    }

    /**
     * Естественный порядок сортировки записей истории:
     * 1. По возрастанию площади.
     * 2. При равной площади — по возрастанию периметра.
     * 3. При равенстве — по номеру расчёта (id).
     */
    @Override
    public int compareTo(CalculationResult other) {
        Objects.requireNonNull(other, "Запись для сравнения не может быть null");
        int areaCompare = Double.compare(this.area, other.area);
        if (areaCompare != 0) {
            return areaCompare;
        }
        int perimeterCompare = Double.compare(this.perimeter, other.perimeter);
        if (perimeterCompare != 0) {
            return perimeterCompare;
        }
        return Integer.compare(this.id, other.id);
    }
}
