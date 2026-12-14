package at.ac.hcw.q02_restricting_inheritance.other;

import at.ac.hcw.q02_restricting_inheritance.Person;

/** Subclass in a DIFFERENT package than Person. */
public class Employee extends Person {

    public Employee(String name, String password) {
        super(name, password);
    }

    @Override
    public String describe() {
        // name:     protected       -> OK, also from another package
        // nickname: package-private -> NOT inherited outside the package:
        //   nickname = "boss";
        //     -> error: nickname is not public in Person; cannot be accessed from outside package
        return "Employee " + name;
    }
}
