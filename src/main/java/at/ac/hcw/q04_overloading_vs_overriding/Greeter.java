package at.ac.hcw.q04_overloading_vs_overriding;

/** Superclass whose greet method gets overridden in GermanGreeter. */
public class Greeter {

    public String greet(String name) {
        return "Hello " + name;
    }
}
