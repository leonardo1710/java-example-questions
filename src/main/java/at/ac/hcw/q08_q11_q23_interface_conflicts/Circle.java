package at.ac.hcw.q08_q11_q23_interface_conflicts;

/** Question 23. Only implements area() and simply uses the default describe(). */
public class Circle implements Shape {

    private final double radius;

    public Circle(double radius) {
        this.radius = radius;
    }

    @Override
    public double area() {
        return Math.PI * radius * radius;
    }
}
