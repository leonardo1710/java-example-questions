package at.ac.hcw.q13_q14_interface_members;

/** Shows what can (and cannot) be declared inside an interface. */
public interface TemperatureSensor {

    // ===== Question 13: nested interface =====

    /**
     * Nested interface. It is implicitly public and static.
     * Outside it is used as TemperatureSensor.Listener, which makes clear that it belongs to sensors.
     */
    interface Listener {
        void onChange(double celsius);
    }

    // ===== Question 14: variables =====

    // Every variable in an interface is implicitly public static final (a constant)
    double ABSOLUTE_ZERO = -273.15;

    // private double offset = 0;
    //   -> error: modifier private not allowed here
    // protected double offset = 0;
    //   -> error: modifier protected not allowed here
    // double offset;
    //   -> error: = expected   (a constant needs a value)

    // ===== Question 14: methods =====

    /** Abstract method, implicitly public abstract. */
    double readCelsius();

    /** default method (Java 8+), inherited by implementing classes. */
    default double readFahrenheit() {
        return toFahrenheit(readCelsius());
    }

    /** default method that uses a private helper. */
    default boolean isPlausible() {
        return isInRange(readCelsius());
    }

    /** static method (Java 8+). Called via TemperatureSensor.toFahrenheit(...), NOT inherited by classes. */
    static double toFahrenheit(double celsius) {
        return celsius * 9 / 5 + 32;
    }

    /** private method (Java 9+). A helper for default methods, invisible from outside. */
    private static boolean isInRange(double celsius) {
        return celsius >= ABSOLUTE_ZERO && celsius < 1000;
    }

    // final double readKelvin();
    //   -> error: modifier final not allowed here
    // protected double readKelvin();
    //   -> error: modifier protected not allowed here
}
