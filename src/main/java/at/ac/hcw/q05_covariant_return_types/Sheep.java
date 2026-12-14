package at.ac.hcw.q05_covariant_return_types;

/**
 * Real-world example from the JDK. Object declares
 *   protected Object clone() throws CloneNotSupportedException
 * and this class overrides it with the return type Sheep instead of Object.
 */
public class Sheep implements Cloneable {

    private final String name;

    public Sheep(String name) {
        this.name = name;
    }

    // Return type Sheep instead of Object (covariant), so callers need no cast
    @Override
    public Sheep clone() {
        try {
            return (Sheep) super.clone(); // the cast happens once, here
        } catch (CloneNotSupportedException e) {
            throw new AssertionError("cannot happen, Sheep implements Cloneable", e);
        }
    }

    @Override
    public String toString() {
        return "Sheep(" + name + ")";
    }
}
