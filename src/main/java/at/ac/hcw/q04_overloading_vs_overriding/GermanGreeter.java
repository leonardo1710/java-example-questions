package at.ac.hcw.q04_overloading_vs_overriding;

/** Subclass that overrides one method and overloads it with a second one. */
public class GermanGreeter extends Greeter {

    /** Overriding. Same name and same parameter list as in Greeter. */
    @Override
    public String greet(String name) {
        return "Hallo " + name;
    }

    /** Overloading. Same name, but a different parameter list. Also possible in a subclass. */
    public String greet(String name, String title) {
        return "Guten Tag " + title + " " + name;
    }
}
