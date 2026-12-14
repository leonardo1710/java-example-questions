package at.ac.hcw.q10_static_vs_dynamic_binding;

/** Question 10: static binding (compile time) vs. dynamic binding (runtime). */
public class Main {

    public static void main(String[] args) {
        Dog dog = new Dog();
        Animal animal = dog; // SAME object, declared type Animal

        System.out.println("=== 1. Dynamic binding: overridden instance methods ===");
        // The object (a Dog) decides at runtime
        System.out.println("  dog.sound()    -> " + dog.sound());
        System.out.println("  animal.sound() -> " + animal.sound());

        System.out.println();
        System.out.println("=== 2. Static binding: static methods, fields ===");
        // The declared type decides at compile time
        System.out.println("  Dog.category()    -> " + Dog.category());
        System.out.println("  animal.category() -> " + animal.category() + "  (bad style, only to show the binding)");
        System.out.println("  dog.name          -> " + dog.name);
        System.out.println("  animal.name       -> " + animal.name);

        System.out.println();
        System.out.println("=== 3. Static binding: private methods ===");
        // describe() is defined in Animal. Inside it, sound() is bound dynamically,
        // but the private secret() and the field name are bound statically to Animal.
        System.out.println("  dog.describe() -> " + dog.describe());

        System.out.println();
        System.out.println("=== 4. Both in one call: overloading is static, overriding is dynamic ===");
        Vet vet = new Vet();
        System.out.println("  vet.treat(dog)    -> " + vet.treat(dog));
        // Declared type Animal, so the compiler picks treat(Animal).
        // Inside it, animal.sound() is still dynamic and runs Dog's version.
        System.out.println("  vet.treat(animal) -> " + vet.treat(animal));
    }
}
