package at.ac.hcw.q04_overloading_vs_overriding;

import java.util.List;

/** Question 4: overloading vs. overriding, and how @Override prevents accidental overloading. */
public class Main {

    public static void main(String[] args) {
        System.out.println("=== 1. Overloading: the compiler picks the method by the argument types ===");
        Printer printer = new Printer();
        printer.print("text");
        printer.print(42);
        printer.print(3.14);          // no print(double), so print(Object) is used
        printer.print("ab", 3);

        Object hidden = "text";       // a String object, but declared as Object
        printer.print(hidden);        // the DECLARED type decides, so print(Object) is chosen

        System.out.println();
        System.out.println("=== 2. Overriding: the object decides at runtime ===");
        Greeter greeter = new Greeter();
        Greeter german = new GermanGreeter(); // declared type Greeter, object is a GermanGreeter
        System.out.println("greeter.greet(\"Anna\")          -> " + greeter.greet("Anna"));
        System.out.println("german.greet(\"Anna\")           -> " + german.greet("Anna"));

        // The overloaded version only exists in GermanGreeter.
        // The declared type Greeter does not know it:
        // german.greet("Anna", "Dr.");
        //   -> error: method greet in class Greeter cannot be applied to given types;
        GermanGreeter germanRef = new GermanGreeter();
        System.out.println("germanRef.greet(\"Anna\", \"Dr.\") -> " + germanRef.greet("Anna", "Dr."));

        System.out.println();
        System.out.println("=== 3. Accidental overloading: equals(BrokenPoint) instead of equals(Object) ===");
        BrokenPoint b1 = new BrokenPoint(1, 2);
        BrokenPoint b2 = new BrokenPoint(1, 2);
        Object b2AsObject = b2;
        System.out.println("b1.equals(b2)              -> " + b1.equals(b2) + "   (overload is chosen)");
        System.out.println("b1.equals(b2AsObject)      -> " + b1.equals(b2AsObject) + "  (Object.equals is chosen)");
        System.out.println("List.of(b1).contains(b2)   -> " + List.of(b1).contains(b2) + "  (List calls equals(Object))");

        System.out.println();
        System.out.println("=== 4. Correct overriding with @Override: equals(Object) ===");
        Point p1 = new Point(1, 2);
        Point p2 = new Point(1, 2);
        Object p2AsObject = p2;
        System.out.println("p1.equals(p2)              -> " + p1.equals(p2));
        System.out.println("p1.equals(p2AsObject)      -> " + p1.equals(p2AsObject));
        System.out.println("List.of(p1).contains(p2)   -> " + List.of(p1).contains(p2));
    }
}
