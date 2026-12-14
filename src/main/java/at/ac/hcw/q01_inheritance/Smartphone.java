package at.ac.hcw.q01_inheritance;

/** Not a Vehicle, but still Chargeable. Implicitly extends only Object. */
public class Smartphone implements Chargeable {

    private final String model;

    public Smartphone(String model) {
        this.model = model;
    }

    @Override
    public void charge() {
        System.out.println("Smartphone " + model + " is charging via USB");
    }

    /** Overrides toString() from Object. */
    @Override
    public String toString() {
        return "Smartphone[" + model + "]";
    }
}
