package at.ac.hcw.q20_this_and_super;

/** Subclass that uses super(...) and this(...). */
public class Student extends Person {

    private final String studentId;

    /** super(...) calls a constructor of the SUPERCLASS. */
    public Student(String name, int age, String studentId) {
        // Since Java 25 statements are allowed BEFORE super(...), as long as they do not use 'this'.
        // Useful to validate arguments before the superclass does any work.
        if (studentId == null || studentId.isBlank()) {
            throw new IllegalArgumentException("studentId must not be empty");
        }
        super(name, age);
        this.studentId = studentId;
        System.out.println("    Student(String, int, String)");
    }

    /** this(...) in a subclass. The other constructor then calls super(...). */
    public Student(String name, String studentId) {
        this(name, 18, studentId);
        System.out.println("    Student(String, String)");
    }

    // this(...) and super(...) together in ONE constructor is not allowed:
    // public Student(String name) {
    //     super(name);
    //     this(name, "S-0");
    // }
    //   -> error: redundant explicit constructor invocation

    @Override
    public String toString() {
        return "Student[" + name + ", " + age + ", " + studentId + "]";
    }
}
