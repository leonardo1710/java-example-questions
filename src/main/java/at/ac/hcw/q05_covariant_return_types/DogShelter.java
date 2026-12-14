package at.ac.hcw.q05_covariant_return_types;

/** Subclass that overrides adopt with a more specific return type. */
public class DogShelter extends AnimalShelter {

    /**
     * Covariant return type. AnimalShelter.adopt() returns Animal,
     * this override returns Dog. That is allowed, because Dog is a subtype of Animal.
     */
    @Override
    public Dog adopt() {
        return new Dog("Rex");
    }

    // A return type that is NOT a subtype is not allowed:
    // @Override
    // public String adopt() { return "Rex"; }
    //   -> error: adopt() in DogShelter cannot override adopt() in AnimalShelter
    //             return type String is not compatible with Animal

    // Covariance only works for reference types. Primitive types must match exactly:
    // @Override
    // public long capacity() { return 20; }
    //   -> error: capacity() in DogShelter cannot override capacity() in AnimalShelter
    //             return type long is not compatible with int
}
