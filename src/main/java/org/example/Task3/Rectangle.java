package org.example.Task3;

import java.util.Objects;

public class Rectangle extends Shape {

    private double a;
    private double b;

    public Rectangle(double a, double b) {
        super(ShapeType.RECTANGLE);
        setA(a);
        setB(b);
    }

    public double getA() {
        return a;
    }

    public void setA(double a) {
        if (a <= 0) {
            throw new IllegalArgumentException("Сторона a должна быть больше 0");
        }
        this.a = a;
    }

    public double getB() {
        return b;
    }

    public void setB(double b) {
        if (b <= 0) {
            throw new IllegalArgumentException("Сторона b должна быть больше 0");
        }
        this.b = b;
    }

    @Override
    public double area() {
        return a * b;
    }

    @Override
    public double perimeter() {
        return 2 * (a + b);
    }

    @Override
    public String getParametersDescription() {
        return "a = " + a + ", b = " + b;
    }

    @Override
    public String getDescription() {
        return super.getDescription() + " | " + getParametersDescription();
    }

    @Override
    public boolean equals(Object o) {
        if (!super.equals(o)) return false;
        Rectangle rectangle = (Rectangle) o;
        return Double.compare(rectangle.a, a) == 0
                && Double.compare(rectangle.b, b) == 0;
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), a, b);
    }

    @Override
    public String toString() {
        return "Rectangle{" + super.toString() + ", a=" + a + ", b=" + b + "}";
    }
}
