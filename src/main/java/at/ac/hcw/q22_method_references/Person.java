package at.ac.hcw.q22_method_references;

/** Provides a constructor, an instance method and a static method to refer to. */
public class Person {

    private final String name;
    private final int age;

    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    /** Used for the constructor reference Person::new with one argument. */
    public Person(String name) {
        this(name, 0);
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    /** Static method with the shape of Comparator.compare(a, b). */
    public static int compareByAge(Person a, Person b) {
        return Integer.compare(a.age, b.age);
    }

    @Override
    public String toString() {
        return name + " (" + age + ")";
    }
}
