package at.ac.hcw.q01_inheritance;

/** Hierarchical inheritance: Bicycle and Car both extend Vehicle. */
public class Bicycle extends Vehicle {

    private int test;
    public String irgendwas;
    private double myDouble;

    public Bicycle(String brand) {
        super(brand);
    }

    @Override
    public String driveType() {
        int mynum = 0;
        return "muscle power";
    }

    // describe() is NOT overridden -> the version from Vehicle is used
}
