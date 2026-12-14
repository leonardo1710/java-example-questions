package at.ac.hcw.q08_q11_q23_interface_conflicts;

/**
 * Question 8. Implements two interfaces that both declare turnOn().
 * ONE method implements both, because both only require that the method exists.
 */
public class Smartphone implements Camera, Phone {

    @Override
    public void turnOn() {
        System.out.println("  Smartphone.turnOn() -> screen on");
    }
}

// If the return types do not match, no single method can satisfy both interfaces:
//
// interface Radio { boolean turnOn(); }
// class SmartRadio implements Camera, Radio { ... }
//   -> error: types Radio and Camera are incompatible;
//             both define turnOn(), but with unrelated return types
