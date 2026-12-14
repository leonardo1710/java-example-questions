package at.ac.hcw.q03_hiding_and_static;

/** Question 3: field hiding and inheritance of static members. */
public class Main {

    public static void main(String[] args) {
        Dog dog = new Dog();
        Animal animalRef = dog; // same object, but declared type Animal

        System.out.println("=== 1. Field hiding: a Dog object has TWO 'sound' variables ===");
        dog.printBothSounds();

        System.out.println();
        System.out.println("=== 2. Fields depend on the declared type, methods on the object ===");
        System.out.println("dog.sound              = " + dog.sound);             // Dog's field
        System.out.println("animalRef.sound        = " + animalRef.sound);       // Animal's field!
        System.out.println("((Animal) dog).sound   = " + ((Animal) dog).sound);  // Animal's field
        System.out.println("animalRef.describe()   = " + animalRef.describe());  // Dog's method (overridden)
        System.out.println("dog.getSound()         = " + dog.getSound());        // method in Animal reads Animal's field

        System.out.println();
        System.out.println("=== 3. Static variables are inherited, but there is only ONE copy ===");
        new Animal(); // the constructor increments count (dog already counted 1)
        System.out.println("Animal.count = " + Animal.count);
        System.out.println("Dog.count    = " + Dog.count + "  (same variable, reached via Dog)");
        Dog.count = 100;
        System.out.println("after Dog.count = 100 -> Animal.count = " + Animal.count);

        System.out.println();
        System.out.println("=== 4. Static methods are inherited, but can only be hidden ===");
        System.out.println("Animal.kingdom()     = " + Animal.kingdom());
        System.out.println("Dog.kingdom()        = " + Dog.kingdom() + "  (inherited from Animal)");
        System.out.println("Animal.category()    = " + Animal.category());
        System.out.println("Dog.category()       = " + Dog.category() + "  (Dog's version hides Animal's)");

        // Calling a static method through a variable is bad style, but shows the difference.
        // The declared type decides at compile time, NOT the object at runtime:
        System.out.println("animalRef.category() = " + animalRef.category() + "  (object is a Dog!)");
    }
}
