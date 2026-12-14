package at.ac.hcw.q08_q11_q23_interface_conflicts;

/**
 * Questions 11 and 23. Top of the diamond.
 *
 *          Animal
 *         /      \
 *      Bird      Horse
 *         \      /
 *         Pegasus
 */
public interface Animal {

    default String sound() {
        return "...";
    }
}
