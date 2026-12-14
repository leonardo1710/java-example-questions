package at.ac.hcw.q01_inheritance;

/** Single inheritance: a Car "is a" Vehicle. */
public class Car extends Vehicle {

    private final int seats;

    public Car(String brand, int seats) {
        super(brand); // call the superclass constructor
        this.seats = seats;
    }

    /** Implements the abstract method from Vehicle. */
    @Override
    public String driveType() {
        return "combustion engine";
    }

    /** Overrides the superclass behaviour and extends it via super.describe(). */
    @Override
    public String describe() {
        return super.describe() + ", car with " + seats + " seats";
    }

    /** New method that only exists in Car (and its subclasses). */
    public void honk() {
        System.out.println(brand + ": Honk honk!"); // inherited protected field is directly usable
    }
}
