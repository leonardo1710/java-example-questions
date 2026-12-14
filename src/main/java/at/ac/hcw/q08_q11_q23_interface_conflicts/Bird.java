package at.ac.hcw.q08_q11_q23_interface_conflicts;

/** Left side of the diamond. Overrides the default from Animal. */
public interface Bird extends Animal {

    @Override
    default String sound() {
        return "Tweet";
    }
}
