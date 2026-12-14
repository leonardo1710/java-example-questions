package at.ac.hcw.q10_static_vs_dynamic_binding;

/** Subclass that redeclares every member of Animal. Only sound() is a real override. */
public class Dog extends Animal {

    public String name = "Rex"; // hides Animal.name

    @Override
    public String sound() { // overrides Animal.sound()
        return "Woof";
    }

    public static String category() { // hides Animal.category()
        return "Dog";
    }

    public String secret() { // new method, Animal.secret() is private
        return "Dog's secret";
    }
}
