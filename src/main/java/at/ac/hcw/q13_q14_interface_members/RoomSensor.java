package at.ac.hcw.q13_q14_interface_members;

import java.util.ArrayList;
import java.util.List;

/** Implements TemperatureSensor and notifies its listeners when the value changes. */
public class RoomSensor implements TemperatureSensor {

    private double celsius;

    // Listener can be used without the prefix here, because RoomSensor implements TemperatureSensor
    private final List<Listener> listeners = new ArrayList<>();

    public void addListener(Listener listener) {
        listeners.add(listener);
    }

    public void setCelsius(double celsius) {
        this.celsius = celsius;
        for (Listener listener : listeners) {
            listener.onChange(celsius);
        }
    }

    @Override
    public double readCelsius() {
        return celsius;
    }
}
