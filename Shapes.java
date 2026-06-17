

package vu.shapes;

public class Shapes {

    public static void main(String[] args) {

        try {

            Shape[] shapes = {
                new Circle(2, "Red", true),
                new Rectangle(3, 4, "Blue", false),
                new Triangle(3, 4, 5, "Green", true)
            };

            System.out.println("===== SHAPE DETAILS =====");

            for (Shape s : shapes) {
                System.out.println(s);
                System.out.println("Area = " + s.getArea());
                System.out.println("Perimeter = " + s.getPerimeter());
                System.out.println();
            }

            Shape largest = shapes[0];

            for (Shape s : shapes) {
                if (s.getArea() > largest.getArea()) {
                    largest = s;
                }
            }

            System.out.println("Largest Shape: " + largest);

            try {
                Triangle badTriangle =
                        new Triangle(1, 2, 10,
                                "Black", false);

            } catch (InvalidShapeException ex) {
                System.out.println("\nException Caught:");
                System.out.println(ex.getMessage());
            }

        } catch (InvalidShapeException ex) {
            System.out.println(ex.getMessage());
        }
    }
}

/* =========================
   INVALID SHAPE EXCEPTION
   ========================= */

class InvalidShapeException extends Exception {

    public InvalidShapeException(String message) {
        super(message);
    }
}

/* =========================
   ABSTRACT SHAPE CLASS
   ========================= */

abstract class Shape {

    protected String color;
    protected boolean filled;

    public Shape() {
        this("White", false);
    }

    public Shape(String color, boolean filled) {
        this.color = color;
        this.filled = filled;
    }

    public abstract double getArea();

    public abstract double getPerimeter();

    public abstract void resize(double factor)
            throws InvalidShapeException;
}

/* =========================
   CIRCLE CLASS
   ========================= */

class Circle extends Shape {

    private double radius;

    public Circle(double radius,
                  String color,
                  boolean filled)
                  throws InvalidShapeException {

        super(color, filled);

        if (radius <= 0) {
            throw new InvalidShapeException(
                    "Radius must be positive");
        }

        this.radius = radius;
    }

    @Override
    public double getArea() {
        return Math.PI * radius * radius;
    }

    @Override
    public double getPerimeter() {
        return 2 * Math.PI * radius;
    }

    @Override
    public void resize(double factor)
            throws InvalidShapeException {

        if (factor <= 0) {
            throw new InvalidShapeException(
                    "Resize factor must be positive");
        }

        radius *= factor;
    }

    @Override
    public String toString() {
        return "Circle [Radius = " + radius + "]";
    }
}

/* =========================
   RECTANGLE CLASS
   ========================= */

class Rectangle extends Shape {

    private double width;
    private double height;

    public Rectangle(double width,
                     double height,
                     String color,
                     boolean filled)
                     throws InvalidShapeException {

        super(color, filled);

        if (width <= 0 || height <= 0) {
            throw new InvalidShapeException(
                    "Width and Height must be positive");
        }

        this.width = width;
        this.height = height;
    }

    @Override
    public double getArea() {
        return width * height;
    }

    @Override
    public double getPerimeter() {
        return 2 * (width + height);
    }

    @Override
    public void resize(double factor)
            throws InvalidShapeException {

        if (factor <= 0) {
            throw new InvalidShapeException(
                    "Resize factor must be positive");
        }

        width *= factor;
        height *= factor;
    }

    @Override
    public String toString() {
        return "Rectangle [Width = "
                + width
                + ", Height = "
                + height + "]";
    }
}

/* =========================
   TRIANGLE CLASS
   ========================= */

class Triangle extends Shape {

    private double side1;
    private double side2;
    private double side3;

    public Triangle(double side1,
                    double side2,
                    double side3,
                    String color,
                    boolean filled)
                    throws InvalidShapeException {

        super(color, filled);

        if (side1 <= 0 ||
            side2 <= 0 ||
            side3 <= 0) {

            throw new InvalidShapeException(
                    "Sides must be positive");
        }

        if (side1 + side2 <= side3 ||
            side1 + side3 <= side2 ||
            side2 + side3 <= side1) {

            throw new InvalidShapeException(
                    "Triangle inequality violated");
        }

        this.side1 = side1;
        this.side2 = side2;
        this.side3 = side3;
    }

    @Override
    public double getArea() {

        double s =
                (side1 + side2 + side3) / 2;

        return Math.sqrt(
                s * (s - side1)
                  * (s - side2)
                  * (s - side3));
    }

    @Override
    public double getPerimeter() {
        return side1 + side2 + side3;
    }

    @Override
    public void resize(double factor)
            throws InvalidShapeException {

        if (factor <= 0) {
            throw new InvalidShapeException(
                    "Resize factor must be positive");
        }

        side1 *= factor;
        side2 *= factor;
        side3 *= factor;
    }

    @Override
    public String toString() {
        return "Triangle ["
                + side1 + ", "
                + side2 + ", "
                + side3 + "]";
    }
}
