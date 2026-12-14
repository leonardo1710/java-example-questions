package at.ac.hcw.q09_q16_static_methods;

/** Superclass with static and instance methods. */
public class Calculator {

    // --- Question 16: static methods can be overloaded ---

    public static int add(int a, int b) {
        return a + b;
    }

    public static double add(double a, double b) {
        return a + b;
    }

    public static int add(int a, int b, int c) {
        return a + b + c;
    }

    // --- Question 16: static method that the subclass hides ---

    public static String name() {
        return "Calculator";
    }

    // --- Question 16: static method that the subclass calls ---

    public static String version() {
        return "v1.0";
    }

    // --- Question 9: the subclass tries to replace these with the "other kind" ---

    /** static here, ScientificCalculator cannot override it with an instance method. */
    public static String info() {
        return "static info() from Calculator";
    }

    /** instance method here, ScientificCalculator cannot replace it with a static method. */
    public String mode() {
        return "instance mode() from Calculator";
    }

    /** Normal instance method, overridden in the subclass for comparison. */
    public String describe() {
        return "basic calculator";
    }
}
