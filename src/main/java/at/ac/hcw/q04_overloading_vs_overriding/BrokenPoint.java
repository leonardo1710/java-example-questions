package at.ac.hcw.q04_overloading_vs_overriding;

import java.util.Objects;

/** Broken version. equals was meant to override, but it only overloads. */
public class BrokenPoint {

    private final int x;
    private final int y;

    public BrokenPoint(int x, int y) {
        this.x = x;
        this.y = y;
    }

    /**
     * Looks like equals, but the parameter type is BrokenPoint instead of Object.
     * So this method OVERLOADS Object.equals(Object) instead of overriding it.
     * With @Override the compiler would have caught the mistake
     *   -> error: method does not override or implement a method from a supertype
     */
    public boolean equals(BrokenPoint other) {
        return other != null && x == other.x && y == other.y;
    }

    // hashCode is correct, so the only problem in this class is equals
    @Override
    public int hashCode() {
        return Objects.hash(x, y);
    }

    @Override
    public String toString() {
        return "BrokenPoint(" + x + ", " + y + ")";
    }
}
