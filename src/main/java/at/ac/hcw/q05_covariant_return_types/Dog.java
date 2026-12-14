package at.ac.hcw.q05_covariant_return_types;

public class Dog extends Animal {

    public Dog(String name) {
        super(name);
    }

    /** Only Dog has this method, Animal does not. */
    public void bark() {
        System.out.println("  " + getName() + ": Woof!");
    }
}
