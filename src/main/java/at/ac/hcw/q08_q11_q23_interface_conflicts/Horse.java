package at.ac.hcw.q08_q11_q23_interface_conflicts;

/** Right side of the diamond. Overrides the default from Animal. */
public interface Horse extends Animal {

    @Override
    default String sound() {
        return "Neigh";
    }
}
