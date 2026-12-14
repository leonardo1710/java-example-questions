package at.ac.hcw.q04_overloading_vs_overriding;

/**
 * Overloading. Several methods in the same class share the name print,
 * but have different parameter lists (type, number or order of parameters).
 */
public class Printer {

    public void print(Object value) {
        System.out.println("  print(Object)      -> " + value);
    }

    public void print(String text) {
        System.out.println("  print(String)      -> " + text);
    }

    public void print(int number) {
        System.out.println("  print(int)         -> " + number);
    }

    public void print(String text, int times) {
        System.out.println("  print(String, int) -> " + text.repeat(times));
    }

    // Only a different return type is NOT enough for overloading:
    // public String print(int number) { return ""; }
    //   -> error: method print(int) is already defined in class Printer
}
