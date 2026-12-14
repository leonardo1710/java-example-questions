package at.ac.hcw.q18_q19_preventing_overriding;

import java.util.ArrayList;
import java.util.List;

/** Question 19. A private class is only possible as a nested class. */
public class ShoppingCart {

    /** private nested class. An internal detail that nobody outside ShoppingCart can see or use. */
    private static class Item {
        private final String name;
        private final double price;

        Item(String name, double price) {
            this.name = name;
            this.price = price;
        }
    }

    private final List<Item> items = new ArrayList<>();

    public void add(String name, double price) {
        items.add(new Item(name, price));
    }

    public double total() {
        double sum = 0;
        for (Item item : items) {
            sum += item.price;
        }
        return sum;
    }

    public String itemNames() {
        List<String> names = new ArrayList<>();
        for (Item item : items) {
            names.add(item.name);
        }
        return String.join(", ", names);
    }
}

// A top level class cannot be private:
// private class Secret { }
//   -> error: modifier private not allowed here
