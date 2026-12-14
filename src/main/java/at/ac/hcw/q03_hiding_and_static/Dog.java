package at.ac.hcw.q03_hiding_and_static;

/** Subclass that hides a field and a static method of Animal. */
public class Dog extends Animal {

    // same name as Animal.sound -> HIDES the superclass field.
    // A Dog object now contains TWO variables called 'sound'.
    public String sound = "Woof";

    /** Shows that both variables exist and how to reach each of them. */
    public void printBothSounds() {
        System.out.println("  sound       = " + sound);       // Dog's field
        System.out.println("  this.sound  = " + this.sound);  // Dog's field
        System.out.println("  super.sound = " + super.sound); // Animal's field
    }

    /** Instance method: really overrides Animal.describe(). */
    @Override
    public String describe() {
        return "I am a dog";
    }

    /**
     * Static method with the same signature: HIDES Animal.category().
     * This is not overriding. @Override is not allowed here
     *   -> error: static methods cannot be annotated with @Override
     */
    public static String category() {
        return "Dog";
    }
}
