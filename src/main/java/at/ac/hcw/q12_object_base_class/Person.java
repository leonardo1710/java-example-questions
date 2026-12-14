package at.ac.hcw.q12_object_base_class;

/**
 * No extends clause, so Person implicitly extends Object.
 * It overrides none of Object's methods and uses their default behaviour.
 */
public class Person implements Named {

    private final String name;

    public Person(String name) {
        this.name = name;
    }

    @Override
    public String name() {
        return name;
    }
}
