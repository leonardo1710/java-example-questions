package at.ac.hcw.q03_hiding_and_static;

/**
 * Superclass with an instance variable that Dog hides, plus static members.
 * Fields are public only to make the demo short.
 */
public class Animal {

    // instance variable Dog declares a field with the same name
    public String sound = "generic animal sound";

    // static variable exists only ONCE, shared by Animal and all subclasses
    public static int count = 0;

    public Animal() {
        count++;
    }

    /** Method that only exists in Animal. It always reads Animal's 'sound'. */
    public String getSound() {
        return sound;
    }

    /** Instance method that Dog overrides (polymorphic). */
    public String describe() {
        return "I am an animal";
    }

    /** Static method that Dog does NOT redeclare, is simply inherited. */
    public static String kingdom() {
        return "Animalia";
    }

    /** Static method that Dog redeclares, so it gets hidden, not overridden. */
    public static String category() {
        return "Animal";
    }
}
