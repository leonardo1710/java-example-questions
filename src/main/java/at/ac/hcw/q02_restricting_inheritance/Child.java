package at.ac.hcw.q02_restricting_inheritance;

/**
 * Subclass for the constructor and initializer demo.
 *
 * Child only declares Child(String). It does NOT get Parent() or Parent(String)
 * as its own constructors, because constructors are not inherited.
 */
public class Child extends Parent {

    static {
        System.out.println("  Child:  static initializer");
    }

    {
        System.out.println("  Child:  instance initializer");
    }

    public Child(String name) {
        super(name); // explicitly chooses which Parent constructor runs
        System.out.println("  Child:  constructor Child(\"" + name + "\")");
    }
}
