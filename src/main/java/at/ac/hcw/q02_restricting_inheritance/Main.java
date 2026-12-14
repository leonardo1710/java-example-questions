package at.ac.hcw.q02_restricting_inheritance;

import at.ac.hcw.q02_restricting_inheritance.other.Employee;

/** Question 2: restricting inheritance, constructors and initializers. */
public class Main {

    public static void main(String[] args) {
        Student student = new Student("Anna", "secret", "Annie", "S-123");
        Employee employee = new Employee("Ben", "hunter2");
        Admin admin = new Admin("Clara", "root");

        System.out.println("=== 1. private: field exists in the object, but is not accessible ===");
        // Student cannot read 'password', but the inherited public method can use it
        System.out.println("student.checkPassword(\"secret\"): " + student.checkPassword("secret"));
        System.out.println("student.checkPassword(\"wrong\"):  " + student.checkPassword("wrong"));
        // student.password;  -> error: password has private access in Person

        System.out.println();
        System.out.println("=== 2. package-private: only visible to subclasses in the same package ===");
        System.out.println(student.describe());  // uses nickname (same package)
        System.out.println(employee.describe()); // cannot use nickname (other package)

        System.out.println();
        System.out.println("=== 3. final method: inherited and usable, but not overridable ===");
        System.out.println("student.getName():  " + student.getName());
        System.out.println("employee.getName(): " + employee.getName());
        System.out.println("admin.getName():    " + admin.getName());

        System.out.println();
        System.out.println("=== 4. final class: cannot be extended at all ===");
        System.out.println(admin.describe() + " -> class Admin is final, no subclass possible");
        // class SuperAdmin extends Admin { }  -> error: cannot inherit from final Admin

        System.out.println();
        System.out.println("=== 5. Constructors and initializers are NOT inherited, but they are executed ===");
        System.out.println("Creating first Child:");
        new Child("Max");
        System.out.println("Creating second Child (static initializers do not run again):");
        new Child("Mia");

        // new Child();
        //   -> error: constructor Child in class Child cannot be applied to given types;
        //   Parent() exists, but Child does not inherit it as its own constructor.
    }
}
