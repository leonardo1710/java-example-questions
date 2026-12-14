package at.ac.hcw.q02_restricting_inheritance;

/** Superclass whose members use different access modifiers. */
public class Person {

    // private: NOT inherited. Subclasses cannot access it directly.
    private final String password;

    // package-private (no modifier): only inherited by subclasses in the SAME package
    String nickname;

    // protected: inherited by all subclasses, also by those in other packages
    protected final String name;

    public Person(String name, String password) {
        this.name = name;
        this.password = password;
    }

    /**
     * Public method that uses the private field. Subclasses inherit this method,
     * so they can USE the password indirectly, but they cannot read it directly.
     */
    public boolean checkPassword(String input) {
        return password.equals(input);
    }

    /** final: inherited and callable in subclasses, but it cannot be overridden. */
    public final String getName() {
        return name;
    }

    /** Normal public method: inherited and may be overridden. */
    public String describe() {
        return "Person " + name + " (password " + maskedPassword() + ")";
    }

    /** private method: NOT inherited, only usable inside Person. */
    private String maskedPassword() {
        return "*".repeat(password.length());
    }
}
