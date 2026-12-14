package org.example.Task3;

import java.util.Objects;

public class Circle extends Shape {

    public static final double PI = 3.14;
    private double radius;

    public Circle(double radius) {
        super(ShapeType.CIRCLE);
        setRadius(radius);
    }

    public double getRadius() {
        return radius;
    }

    public void setRadius(double radius) {
        if (radius <= 0) {
            throw new IllegalArgumentException("Радиус должен быть больше 0");
        }
        this.radius = radius;
    }

    @Override
    public double area() {
        return PI * radius * radius;
    }

    @Override
    public double perimeter() {
        return 2 * PI * radius;
    }

    @Override
    public String getParametersDescription() {
        return "r = " + radius;
    }

    @Override
    public String getDescription() {
        return super.getDescription() + " | " + getParametersDescription();
    }

    @Override
    public boolean equals(Object o) {
        if (!super.equals(o)) return false;
        Circle circle = (Circle) o;
        return Double.compare(circle.radius, radius) == 0;
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), radius);
    }

    @Override
    public String toString() {
        return "Circle{" + super.toString() + ", radius=" + radius + "}";
    }
}
