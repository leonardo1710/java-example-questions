package at.ac.hcw.q08_q11_q23_interface_conflicts;

/**
 * Bottom of the diamond. Bird and Horse both have a default sound().
 * Java does not pick one silently. Pegasus MUST override sound(), otherwise
 *   -> error: types Bird and Horse are incompatible;
 *             class Pegasus inherits unrelated defaults for sound() from types Bird and Horse
 */
public class Pegasus implements Bird, Horse {

    @Override
    public String sound() {
        // InterfaceName.super.method() calls the default of exactly that interface
        return Bird.super.sound() + " + " + Horse.super.sound();
    }
}
