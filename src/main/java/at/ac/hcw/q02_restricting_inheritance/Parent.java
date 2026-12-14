package at.ac.hcw.q02_restricting_inheritance;

/** Superclass for the constructor and initializer demo. Every step prints a line. */
public class Parent {

    // static initializer: runs ONCE, when the class is loaded
    static {
        System.out.println("  Parent: static initializer");
    }

    // instance initializer: runs for EVERY new object, before the constructor body
    {
        System.out.println("  Parent: instance initializer");
    }

    public Parent() {
        System.out.println("  Parent: constructor Parent()");
    }

    public Parent(String name) {
        System.out.println("  Parent: constructor Parent(\"" + name + "\")");
    }
}
