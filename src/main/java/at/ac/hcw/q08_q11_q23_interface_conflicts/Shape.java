package at.ac.hcw.q08_q11_q23_interface_conflicts;

/**
 * Question 23. Imagine version 1 of this interface only had area().
 * describe() was added later as a default method. Existing implementations
 * like Circle still compile without any change, because they inherit the default.
 */
public interface Shape {

    double area();

    default String describe() {
        return getClass().getSimpleName() + " with area " + Math.round(area() * 100) / 100.0;
    }
}
