package at.ac.hcw.q13_q14_interface_members;

import java.util.Map;

/** Questions 13 and 14: nested interfaces and what is allowed inside an interface. */
public class Main {

    public static void main(String[] args) {
        RoomSensor sensor = new RoomSensor();

        System.out.println("=== 1. Question 13: nested interface TemperatureSensor.Listener ===");
        TemperatureSensor.Listener display = new Display();
        sensor.addListener(display);
        sensor.setCelsius(21.5);

        System.out.println();
        System.out.println("=== 2. Question 13: JDK example Map.Entry ===");
        Map<String, Integer> ages = Map.of("Anna", 23);
        for (Map.Entry<String, Integer> entry : ages.entrySet()) {
            System.out.println("  Map.Entry " + entry.getKey() + " = " + entry.getValue());
        }

        System.out.println();
        System.out.println("=== 3. Question 14: variables are public static final constants ===");
        System.out.println("  TemperatureSensor.ABSOLUTE_ZERO -> " + TemperatureSensor.ABSOLUTE_ZERO);
        System.out.println("  RoomSensor.ABSOLUTE_ZERO        -> " + RoomSensor.ABSOLUTE_ZERO + "  (constants are inherited)");
        // TemperatureSensor.ABSOLUTE_ZERO = 0;
        //   -> error: cannot assign a value to static final variable ABSOLUTE_ZERO

        System.out.println();
        System.out.println("=== 4. Question 14: static methods are allowed, but only called via the interface ===");
        System.out.println("  TemperatureSensor.toFahrenheit(100) -> " + TemperatureSensor.toFahrenheit(100));
        // RoomSensor.toFahrenheit(100);
        //   -> error: cannot find symbol   (static interface methods are not inherited)

        System.out.println();
        System.out.println("=== 5. Question 14: default methods using a private helper ===");
        System.out.println("  sensor.readFahrenheit() -> " + sensor.readFahrenheit());
        System.out.println("  sensor.isPlausible()    -> " + sensor.isPlausible());
        sensor.setCelsius(-500);
        System.out.println("  sensor.isPlausible()    -> " + sensor.isPlausible() + "  (below absolute zero)");
    }
}
