package org.example.Task3;

import java.util.Objects;

/**
 * Абстрактный базовый класс геометрической фигуры.
 * Использует перечисление ShapeType вместо хранения названия и формулы в виде обычных строк.
 *
 * Критерий сравнения (Comparable<Shape>):
 * 1. По возрастанию площади (area()).
 * 2. При равной площади — по возрастанию периметра (perimeter()).
 * 3. При равном периметре — по названию фигуры (getName()).
 */
public abstract class Shape implements Comparable<Shape> {

    private final ShapeType type; // тип фигуры из перечисления ShapeType

    public Shape(ShapeType type) {
        this.type = Objects.requireNonNull(type, "Тип фигуры не может быть null");
    }

    public ShapeType getType() {
        return type;
    }

    public String getName() {
        return type.getDisplayName();
    }

    public String getFormula() {
        return type.getAreaFormula();
    }

    // Абстрактные методы для переопределения в наследниках
    public abstract double area();

    public abstract double perimeter();

    public abstract String getParametersDescription();

    /**
     * Общий метод. В наследниках переопределяется и добавляет параметры конкретной фигуры.
     */
    public String getDescription() {
        return getName() + " (формула: " + getFormula() + ")";
    }

    /**
     * Естественный порядок сравнения фигур для стандартной сортировки Java.
     */
    @Override
    public int compareTo(Shape other) {
        Objects.requireNonNull(other, "Фигура для сравнения не может быть null");
        int areaCompare = Double.compare(this.area(), other.area());
        if (areaCompare != 0) {
            return areaCompare;
        }
        int perimeterCompare = Double.compare(this.perimeter(), other.perimeter());
        if (perimeterCompare != 0) {
            return perimeterCompare;
        }
        return this.getName().compareTo(other.getName());
    }

    @Override
    public String toString() {
        return getClass().getSimpleName()
                + "{type=" + type
                + ", name='" + getName()
                + "', formula='" + getFormula() + "'}";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Shape shape = (Shape) o;
        return type == shape.type;
    }

    @Override
    public int hashCode() {
        return Objects.hash(type);
    }
}
