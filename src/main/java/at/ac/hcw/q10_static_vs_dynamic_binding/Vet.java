package at.ac.hcw.q10_static_vs_dynamic_binding;

/** Overloaded methods. Which one is called is decided at compile time (static binding). */
public class Vet {

    public String treat(Animal animal) {
        return "treat(Animal) for an animal that says " + animal.sound();
    }

    public String treat(Dog dog) {
        return "treat(Dog) for a dog that says " + dog.sound();
    }
}
