package at.ac.hcw.q05_covariant_return_types;

/** Question 5: covariant return types when overriding. */
public class Main {

    public static void main(String[] args) {
        System.out.println("=== 1. Superclass method returns Animal ===");
        AnimalShelter shelter = new AnimalShelter();
        Animal animal = shelter.adopt();
        System.out.println("  shelter.adopt() -> " + animal.getName());

        System.out.println();
        System.out.println("=== 2. Overriding method returns Dog, so no cast is needed ===");
        DogShelter dogShelter = new DogShelter();
        Dog dog = dogShelter.adopt(); // compiler knows the result is a Dog
        dog.bark();
        // Without the covariant return type we would need a cast:
        //   Dog dog = (Dog) dogShelter.adopt();

        System.out.println();
        System.out.println("=== 3. Through a superclass reference, the declared return type is Animal ===");
        AnimalShelter shelterRef = dogShelter;
        Animal adopted = shelterRef.adopt(); // DogShelter.adopt() runs (dynamic binding) ...
        System.out.println("  object returned: " + adopted.getClass().getSimpleName());
        // ... but the compiler only knows the return type of AnimalShelter.adopt():
        // Dog d = shelterRef.adopt();
        //   -> error: incompatible types: Animal cannot be converted to Dog
        if (adopted instanceof Dog d) {
            d.bark();
        }

        System.out.println();
        System.out.println("=== 4. JDK example: clone() returns Sheep instead of Object ===");
        Sheep dolly = new Sheep("Dolly");
        Sheep copy = dolly.clone(); // no (Sheep) cast needed
        System.out.println("  original: " + dolly + ", copy: " + copy + ", same object? " + (dolly == copy));
    }
}
