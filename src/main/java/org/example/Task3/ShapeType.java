package org.example.Task3;

/**
 * Перечисление допустимых типов геометрических фигур в калькуляторе.
 * Расширено дополнительными полями: отображаемое название и формула площади.
 */
public enum ShapeType {
    CIRCLE("Круг", "S = 3.14 * r * r"),
    RECTANGLE("Прямоугольник", "S = a * b");

    private final String displayName; // название фигуры на русском
    private final String areaFormula; // формула расчёта площади

    ShapeType(String displayName, String areaFormula) {
        this.displayName = displayName;
        this.areaFormula = areaFormula;
    }

    public String getDisplayName() {
        return displayName;
    }

    public String getAreaFormula() {
        return areaFormula;
    }
}
