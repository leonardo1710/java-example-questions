package at.ac.hcw.q20_this_and_super;

/** Superclass with two constructors. One delegates to the other with this(...). */
public class Person {

    protected final String name;
    protected final int age;

    /** The "main" constructor. All other constructors end up here. */
    public Person(String name, int age) {
        // super(); is inserted automatically here and calls Object()
        this.name = name;
        this.age = age;
        System.out.println("    Person(String, int)");
    }

    /** this(...) calls another constructor of the SAME class. Avoids duplicated code. */
    public Person(String name) {
        this(name, 0);
        System.out.println("    Person(String)");
    }

    // A constructor cannot call itself (directly or through other constructors):
    // public Person() { this(); }
    //   -> error: recursive constructor invocation
}
