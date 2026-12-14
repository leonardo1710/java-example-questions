package at.ac.hcw.q01_inheritance;

/**
 * Abstract superclass. It cannot be instantiated directly, but it passes shared
 * state and shared behaviour on to all of its subclasses.
 *
 * <p>Without an {@code extends} clause the class implicitly extends {@code Object}.</p>
 */
public abstract class Vehicle {

    // protected: directly visible in subclasses
    protected final String brand;

    // private: not directly accessible in subclasses, they use the public methods instead
    private int mileage;

    protected Vehicle(String brand) {
        this.brand = brand;
    }

    /** Concrete method: inherited unchanged by all subclasses (code reuse). */
    public void drive(int km) {
        mileage += km;
        System.out.println(brand + " drives " + km + " km using " + driveType()
                + ". Mileage: " + mileage + " km");
    }

    public int getMileage() {
        return mileage;
    }

    /** Abstract method: every concrete subclass MUST implement it. */
    public abstract String driveType();

    /** Method with default behaviour that subclasses may override. */
    public String describe() {
        return "Vehicle by " + brand;
    }
}
