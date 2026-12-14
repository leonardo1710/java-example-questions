package at.ac.hcw.q01_inheritance;

/**
 * Multilevel inheritance: ElectricCar -> Car -> Vehicle -> Object.
 * Additionally the class implements the Chargeable interface.
 * Exactly ONE superclass, but any number of interfaces.
 */
public class ElectricCar extends Car implements Chargeable {

    private int batteryPercent = 20;

    public ElectricCar(String brand, int seats) {
        super(brand, seats);
    }

    /** Overrides the implementation from Car once more. */
    @Override
    public String driveType() {
        return "electric motor";
    }

    /** Implements the interface method. */
    @Override
    public void charge() {
        batteryPercent = 100;
        System.out.println(brand + " is fully charged (" + batteryPercent + " %)");
    }
}
