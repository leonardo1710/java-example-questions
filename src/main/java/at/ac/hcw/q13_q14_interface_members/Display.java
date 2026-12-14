package at.ac.hcw.q13_q14_interface_members;

/** Implements the nested interface. The prefix shows where Listener belongs. */
public class Display implements TemperatureSensor.Listener {

    @Override
    public void onChange(double celsius) {
        System.out.println("  Display shows " + celsius + " °C");
    }
}
