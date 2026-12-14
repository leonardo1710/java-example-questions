package at.ac.hcw.q18_q19_preventing_overriding;

/**
 * Question 19. Private constructor, but subclasses are still possible: nested classes
 * are inside Shape and may therefore call the private constructor.
 * Result: Circle and Square are the ONLY subclasses that can ever exist.
 */
public abstract class Shape {

    private Shape() {
    }

    public abstract double area();

    public static final class Circle extends Shape {
        private final double radius;

        public Circle(double radius) {
            super(); // allowed, Circle is nested inside Shape
            this.radius = radius;
        }

        @Override
        public double area() {
            return Math.PI * radius * radius;
        }
    }

    public static final class Square extends Shape {
        private final double side;

        public Square(double side) {
            this.side = side; // super() is inserted automatically, also allowed
        }

        @Override
        public double area() {
            return side * side;
        }
    }
}

// Outside of Shape this fails:
// class Triangle extends Shape { public double area() { return 0; } }
//   -> error: Shape() has private access in Shape
