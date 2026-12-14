package at.ac.hcw.q01_inheritance;

/**
 * Interface: describes a capability independent of the class hierarchy.
 * Classes that have nothing in common (ElectricCar, Smartphone)
 * can still share a common type this way.
 */
public interface Chargeable {

    void charge();
}
