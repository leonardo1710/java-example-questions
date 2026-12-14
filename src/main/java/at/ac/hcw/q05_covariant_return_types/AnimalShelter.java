package at.ac.hcw.q05_covariant_return_types;

/** Superclass. Its adopt method returns the general type Animal. */
public class AnimalShelter {

    public Animal adopt() {
        return new Animal("Unknown animal");
    }

    public int capacity() {
        return 10;
    }
}
