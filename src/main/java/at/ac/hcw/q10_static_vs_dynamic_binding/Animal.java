package at.ac.hcw.q10_static_vs_dynamic_binding;

/** Superclass with one member for each kind of binding. */
public class Animal {

    // field -> static binding (Dog hides it)
    public String name = "some animal";

    // overridable instance method -> dynamic binding
    public String sound() {
        return "...";
    }

    // static method -> static binding (Dog hides it)
    public static String category() {
        return "Animal";
    }

    // private method -> static binding (cannot be overridden)
    private String secret() {
        return "Animal's secret";
    }

    /** Uses all three from inside Animal, so we can see which version is bound. */
    public String describe() {
        return "sound() = " + sound()      // dynamic, runs Dog's version on a Dog
                + ", secret() = " + secret() // static, always Animal's private method
                + ", name = " + name;        // static, always Animal's field
    }
}
