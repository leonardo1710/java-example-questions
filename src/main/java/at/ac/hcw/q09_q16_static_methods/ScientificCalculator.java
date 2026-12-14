package at.ac.hcw.q09_q16_static_methods;

/** Subclass that hides, overloads and calls static methods of Calculator. */
public class ScientificCalculator extends Calculator {

    // --- Question 9: instance method cannot override a static method ---

    // public String info() { return "instance info()"; }
    //   -> error: info() in ScientificCalculator cannot override info() in Calculator
    //             overridden method is static

    // --- Question 9: static method cannot override an instance method ---

    // public static String mode() { return "static mode()"; }
    //   -> error: mode() in ScientificCalculator cannot override mode() in Calculator
    //             overriding method is static

    // --- Question 16: static methods can only be hidden, not overridden ---

    /** Same signature as Calculator.name(). This HIDES it (no @Override possible). */
    public static String name() {
        return "ScientificCalculator";
    }

    // --- Question 16: overloading an inherited static method ---

    /** Overloads the inherited add methods with a new parameter list. */
    public static double add(double a, double b, double c) {
        return a + b + c;
    }

    // --- Question 16: a static method of the subclass calls a static method of the superclass ---

    public static String fullVersion() {
        String viaClassName = Calculator.version(); // explicit, always works
        String inherited = version();               // inherited, works because it is not hidden
        // super.version();
        //   -> error: non-static variable super cannot be referenced from a static context
        return name() + " " + inherited + " (based on " + Calculator.name() + " " + viaClassName + ")";
    }

    /** Normal instance method override, for comparison with the hidden static method. */
    @Override
    public String describe() {
        return "scientific calculator";
    }
}
