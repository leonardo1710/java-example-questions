package at.ac.hcw.q22_method_references;

/** An object whose instance method is referenced via greeter::greet. */
public class Greeter {

    private final String greeting;

    public Greeter(String greeting) {
        this.greeting = greeting;
    }

    public String greet(String name) {
        return greeting + " " + name;
    }
}
