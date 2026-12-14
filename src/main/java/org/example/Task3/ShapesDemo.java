package org.example.Task3;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;

/**
 * Практическая работа №6 (продолжение проекта геометрического калькулятора).
 * Демонстрирует:
 * - перечисление ShapeType с дополнительными полями и использованием в switch;
 * - неизменяемую запись (record) CalculationResult с реализацией Comparable<CalculationResult>;
 * - использование enum и record в рабочих сценариях (расчёт, история, сортировка, фильтрация).
 */
public class ShapesDemo {

    private static final int EXIT_OPTION = 9;
    private static final Scanner scanner = new Scanner(System.in);
    private static final List<Shape> userShapes = new ArrayList<>();
    private static final List<CalculationResult> calculationHistory = new ArrayList<>();
    private static int nextCalculationId = 1;

    public static void main(String[] args) {
        boolean running = true;
        while (running) {
            printMenu();
            int choice = readInt("Выберите пункт меню: ");
            switch (choice) {
                case 1 -> performCalculation(ShapeType.CIRCLE);
                case 2 -> performCalculation(ShapeType.RECTANGLE);
                case 3 -> showAndSortUserShapes();
                case 4 -> showCalculationHistory();
                case 5 -> filterHistoryByType();
                case 6 -> demonstrateEnumAndRecord();
                case 7 -> printAboutProgram();
                case 8 -> printAboutDeveloper();
                case EXIT_OPTION -> {
                    System.out.println("Выход из программы. До свидания!");
                    running = false;
                }
                default -> System.out.println("Ошибка: такого пункта меню нет. Попробуйте снова.");
            }
        }
    }

    static void printMenu() {
        System.out.println("\n========================================");
        System.out.println("        ГЛАВНОЕ МЕНЮ ПРОГРАММЫ");
        System.out.println("========================================");
        System.out.println("1. Выполнить расчёт для круга");
        System.out.println("2. Выполнить расчёт для прямоугольника");
        System.out.println("3. Показать и отсортировать добавленные фигуры (Shape)");
        System.out.println("4. История расчётов и сортировка (record CalculationResult)");
        System.out.println("5. Фильтрация истории по типу фигуры (enum ShapeType)");
        System.out.println("6. Готовая демонстрация (Shape, enum ShapeType, record)");
        System.out.println("7. Информация о программе");
        System.out.println("8. Информация о разработчике");
        System.out.println("9. Выход");
        System.out.println("========================================");
    }

    /**
     * Общий рабочий сценарий расчёта фигуры по её типу (enum ShapeType).
     * Использует switch-выражение по перечислению и сохраняет результат как record CalculationResult.
     */
    static void performCalculation(ShapeType type) {
        System.out.println("\n--- Расчёт: " + type.getDisplayName()
                + " (" + type.getAreaFormula() + ") ---");

        Shape shape = switch (type) {
            case CIRCLE -> createCircleFromInput();
            case RECTANGLE -> createRectangleFromInput();
        };

        if (shape == null) {
            System.out.println("Расчёт отменён.");
            return;
        }

        outputResult(shape);
        userShapes.add(shape);

        CalculationResult result = CalculationResult.fromShape(nextCalculationId++, shape);
        calculationHistory.add(result);

        System.out.println("Сохранено в историю: " + result.formatLine());
        System.out.println("Всего расчётов в истории: " + calculationHistory.size());
    }

    static Shape createCircleFromInput() {
        Double r = readDouble("Введите радиус (r > 0), или 'exit' для отмены: ");
        if (r == null) {
            return null;
        }
        try {
            return new Circle(r);
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка ввода: " + e.getMessage());
            return null;
        }
    }

    static Shape createRectangleFromInput() {
        Double a = readDouble("Введите сторону a (a > 0), или 'exit' для отмены: ");
        if (a == null) {
            return null;
        }
        Double b = readDouble("Введите сторону b (b > 0), или 'exit' для отмены: ");
        if (b == null) {
            return null;
        }
        try {
            return new Rectangle(a, b);
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка ввода: " + e.getMessage());
            return null;
        }
    }

    /**
     * Общий метод вывода результата для любой фигуры через абстрактный тип Shape.
     */
    static void outputResult(Shape shape) {
        System.out.println(shape.getDescription());
        System.out.printf("Площадь  = %.2f%n", shape.area());
        System.out.printf("Периметр = %.2f%n", shape.perimeter());
    }

    /**
     * Показывает добавленные пользователем фигуры и сортирует их через Collections.sort().
     */
    static void showAndSortUserShapes() {
        if (userShapes.isEmpty()) {
            System.out.println("\nСписок добавленных фигур пуст.");
            System.out.println("Добавьте фигуры через пункты 1–2 или запустите демонстрацию (пункт 6).");
            return;
        }

        System.out.println("\n=== Добавленные фигуры ДО сортировки ===");
        printShapes(userShapes);

        List<Shape> sorted = new ArrayList<>(userShapes);
        Collections.sort(sorted);

        System.out.println("\n=== Добавленные фигуры ПОСЛЕ Collections.sort() ===");
        System.out.println("(по возрастанию площади, при равенстве — по периметру и названию)");
        printShapes(sorted);
        printSummary(sorted);
    }

    /**
     * Рабочий сценарий для record CalculationResult:
     * просмотр истории расчётов, сортировка через Comparable и статистика по ShapeType.
     */
    static void showCalculationHistory() {
        if (calculationHistory.isEmpty()) {
            System.out.println("\nИстория расчётов пуста.");
            System.out.println("Выполните расчёты через пункты 1–2 или запустите демонстрацию (пункт 6).");
            return;
        }

        System.out.println("\n=== История расчётов (в порядке добавления) ===");
        printHistory(calculationHistory);

        List<CalculationResult> sorted = new ArrayList<>(calculationHistory);
        Collections.sort(sorted);

        System.out.println("\n=== История расчётов ПОСЛЕ Collections.sort() (Comparable<CalculationResult>) ===");
        System.out.println("(по возрастанию площади; при равенстве — по периметру и номеру расчёта)");
        printHistory(sorted);
        printHistorySummary(sorted);
    }

    /**
     * Рабочий сценарий фильтрации истории расчётов по значению перечисления ShapeType.
     */
    static void filterHistoryByType() {
        if (calculationHistory.isEmpty()) {
            System.out.println("\nИстория расчётов пуста. Сначала выполните хотя бы один расчёт (пункты 1–2).");
            return;
        }

        ShapeType[] types = ShapeType.values();
        System.out.println("\nВыберите тип фигуры для фильтрации:");
        for (int i = 0; i < types.length; i++) {
            System.out.printf("%d. %s (%s)%n",
                    i + 1, types[i].getDisplayName(), types[i].getAreaFormula());
        }

        int choice = readInt("Номер типа фигуры: ");
        if (choice < 1 || choice > types.length) {
            System.out.println("Ошибка: неверный номер типа фигуры.");
            return;
        }

        ShapeType selectedType = types[choice - 1];
        List<CalculationResult> filtered = new ArrayList<>();
        for (CalculationResult result : calculationHistory) {
            if (result.shapeType() == selectedType) {
                filtered.add(result);
            }
        }

        if (filtered.isEmpty()) {
            System.out.println("В истории нет расчётов для типа: " + selectedType.getDisplayName());
            return;
        }

        Collections.sort(filtered);
        System.out.println("\n=== Расчёты типа \"" + selectedType.getDisplayName() + "\" (отсортированы) ===");
        printHistory(filtered);
    }

    /**
     * Готовая демонстрация возможностей проекта:
     * - enum ShapeType с дополнительными полями и switch;
     * - record CalculationResult с интерфейсом Comparable<CalculationResult> и встроенной сортировкой;
     * - полиморфизм и сортировка фигур Shape.
     */
    static void demonstrateEnumAndRecord() {
        System.out.println("\n=== 1. Доступные типы фигур (enum ShapeType с дополнительными полями) ===");
        for (ShapeType type : ShapeType.values()) {
            System.out.printf("- %s: название = \"%s\", формула площади = \"%s\"%n",
                    type.name(), type.getDisplayName(), type.getAreaFormula());
        }

        List<Shape> demoShapes = new ArrayList<>();
        demoShapes.add(new Circle(5));         // S = 78.50, P = 31.40
        demoShapes.add(new Rectangle(3, 8));   // S = 24.00, P = 22.00
        demoShapes.add(new Circle(1.5));       // S = 7.07,  P = 9.42
        demoShapes.add(new Rectangle(4, 6));   // S = 24.00, P = 20.00 (площадь равна, периметр меньше)
        demoShapes.add(new Circle(3));         // S = 28.26, P = 18.84

        List<CalculationResult> demoHistory = new ArrayList<>();
        int demoId = 1;
        for (Shape shape : demoShapes) {
            demoHistory.add(CalculationResult.fromShape(demoId++, shape));
        }

        System.out.println("\n=== 2. Записи истории (record CalculationResult) ДО сортировки ===");
        printHistory(demoHistory);

        // Встроенная сортировка работает благодаря реализации Comparable<CalculationResult>
        Collections.sort(demoHistory);

        System.out.println("\n=== 3. Записи истории ПОСЛЕ Collections.sort(demoHistory) ===");
        printHistory(demoHistory);
        printHistorySummary(demoHistory);

        System.out.println("\n=== 4. Свойства record (неизменяемость, equals, hashCode, toString) ===");
        CalculationResult first = demoHistory.get(0);
        CalculationResult sameCopy = new CalculationResult(
                first.id(), first.shapeType(), first.parameters(), first.area(), first.perimeter());
        System.out.println("first.toString()       = " + first);
        System.out.println("first.equals(sameCopy) = " + first.equals(sameCopy));
        System.out.println("first.hashCode()       = " + first.hashCode());
        System.out.println("sameCopy.hashCode()    = " + sameCopy.hashCode());
        System.out.println("Наследование: record неявно наследует java.lang.Record и является final,");
        System.out.println("поэтому extends для классов запрещён, но реализация интерфейсов (Comparable) поддерживается.");
    }

    static void printShapes(List<Shape> shapes) {
        int index = 1;
        for (Shape shape : shapes) {
            System.out.printf("%d. %s%n", index++, shape.getDescription());
            System.out.printf("   площадь = %.2f | периметр = %.2f%n", shape.area(), shape.perimeter());
        }
    }

    static void printSummary(List<Shape> shapes) {
        double totalArea = 0.0;
        double totalPerimeter = 0.0;
        for (Shape shape : shapes) {
            totalArea += shape.area();
            totalPerimeter += shape.perimeter();
        }
        Shape minShape = Collections.min(shapes);
        Shape maxShape = Collections.max(shapes);

        System.out.println("\n=== Итоги по списку фигур ===");
        System.out.printf("Всего фигур: %d | Суммарная площадь: %.2f | Суммарный периметр: %.2f%n",
                shapes.size(), totalArea, totalPerimeter);
        System.out.printf("Наименьшая фигура: %s (S = %.2f)%n", minShape.getDescription(), minShape.area());
        System.out.printf("Наибольшая фигура: %s (S = %.2f)%n", maxShape.getDescription(), maxShape.area());
    }

    static void printHistory(List<CalculationResult> history) {
        for (CalculationResult result : history) {
            System.out.println("  " + result.formatLine());
        }
    }

    /**
     * Сводка по истории расчётов: подсчёт по типам фигур через switch и поиск min/max через Comparable.
     */
    static void printHistorySummary(List<CalculationResult> history) {
        int circlesCount = 0;
        int rectanglesCount = 0;
        double totalArea = 0.0;

        for (CalculationResult result : history) {
            totalArea += result.area();
            switch (result.shapeType()) {
                case CIRCLE -> circlesCount++;
                case RECTANGLE -> rectanglesCount++;
            }
        }

        CalculationResult minResult = Collections.min(history);
        CalculationResult maxResult = Collections.max(history);

        System.out.println("\n=== Сводка по истории расчётов ===");
        System.out.printf("Всего записей: %d (кругов: %d, прямоугольников: %d)%n",
                history.size(), circlesCount, rectanglesCount);
        System.out.printf("Суммарная площадь: %.2f%n", totalArea);
        System.out.println("Минимальный результат:  " + minResult.formatLine());
        System.out.println("Максимальный результат: " + maxResult.formatLine());
    }

    static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = scanner.nextLine().trim();
            if (line.equalsIgnoreCase("exit") || line.equalsIgnoreCase("выход")) {
                return EXIT_OPTION;
            }
            try {
                return Integer.parseInt(line);
            } catch (NumberFormatException e) {
                System.out.println("Ошибка: введите целое число (или 'exit' для выхода).");
            }
        }
    }

    static Double readDouble(String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = scanner.nextLine().trim();
            if (line.equalsIgnoreCase("exit") || line.equalsIgnoreCase("выход")) {
                return null;
            }
            try {
                return Double.parseDouble(line);
            } catch (NumberFormatException e) {
                System.out.println("Ошибка: введено не число. Попробуйте снова.");
            }
        }
    }

    static void printAboutProgram() {
        System.out.println("\n--- О программе ---");
        System.out.println("Название: Калькулятор геометрических фигур (ООП, практика №6)");
        System.out.println("Назначение: расчёт площади и периметра круга и прямоугольника");
        System.out.println("            с использованием перечисления ShapeType (enum + switch),");
        System.out.println("            неизменяемой записи CalculationResult (record + Comparable),");
        System.out.println("            а также иерархии Shape -> Circle, Rectangle.");
    }

    static void printAboutDeveloper() {
        System.out.println("\n--- О разработчике ---");
        System.out.println("Студент: Видякин Михаил Александрович");
        System.out.println("Группа: РИ-250912");
        System.out.println("Учебное заведение: УрФУ");
    }
}
