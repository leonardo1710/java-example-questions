package at.ac.hcw.q08_q11_q23_interface_conflicts;

/** Question 23. A default method can be overridden like any other method. */
public class Square implements Shape {

    private final double side;

    public Square(double side) {
        this.side = side;
    }

    @Override
    public double area() {
        return side * side;
    }

    @Override
    public String describe() {
        return "Square " + side + " x " + side;
    }
}
