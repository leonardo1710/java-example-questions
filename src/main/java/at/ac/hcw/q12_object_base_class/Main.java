package at.ac.hcw.q12_object_base_class;

import java.util.HashSet;
import java.util.Set;

/** Question 12: Object as the base class of all classes. */
public class Main {

    public static void main(String[] args) {
        System.out.println("=== 1. Every class extends Object ===");
        System.out.println("  Person.class.getSuperclass() -> " + Person.class.getSuperclass().getName());
        System.out.println("  String.class.getSuperclass() -> " + String.class.getSuperclass().getName());
        // So an Object variable can hold any object, even arrays
        Object[] anything = {new Person("Anna"), "a String", 42, new int[]{1, 2}};
        for (Object o : anything) {
            System.out.println("  stored in Object[]: " + o.getClass().getSimpleName());
        }

        System.out.println();
        System.out.println("=== 2. Inherited default behaviour (Person overrides nothing) ===");
        Person p1 = new Person("Anna");
        Person p2 = new Person("Anna");
        System.out.println("  p1.toString()   -> " + p1);               // ClassName@hexHashCode
        System.out.println("  p1.equals(p2)   -> " + p1.equals(p2));    // same as p1 == p2
        System.out.println("  p1.hashCode()   -> " + p1.hashCode());
        System.out.println("  p2.hashCode()   -> " + p2.hashCode());
        System.out.println("  p1.getClass()   -> " + p1.getClass());    // final, cannot be overridden

        System.out.println();
        System.out.println("=== 3. Overridden behaviour (Book overrides toString, equals, hashCode) ===");
        Book b1 = new Book("978-3", "Java");
        Book b2 = new Book("978-3", "Java");
        System.out.println("  b1.toString()   -> " + b1);
        System.out.println("  b1.equals(b2)   -> " + b1.equals(b2));
        System.out.println("  b1.hashCode() == b2.hashCode() -> " + (b1.hashCode() == b2.hashCode()));
        // Collections rely on equals and hashCode
        Set<Object> set = new HashSet<>();
        set.add(p1);
        set.add(p2);
        set.add(b1);
        set.add(b2);
        System.out.println("  HashSet with p1, p2, b1, b2 has size " + set.size() + "  (both Persons, but only one Book)");

        System.out.println();
        System.out.println("=== 4. Interfaces do not extend Object ===");
        System.out.println("  Named.class.getSuperclass() -> " + Named.class.getSuperclass());
        // Still, Object's public methods can be called on an interface reference,
        // because every object that implements an interface is an Object
        Named named = p1;
        System.out.println("  named.name()                -> " + named.name());
        System.out.println("  named.toString()            -> " + named.toString());
        System.out.println("  named.equals(p1)            -> " + named.equals(p1));
    }
}
