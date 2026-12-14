package at.ac.hcw.q02_restricting_inheritance;

/** Subclass in the SAME package as Person. */
public class Student extends Person {

    private final String studentId;

    public Student(String name, String password, String nickname, String studentId) {
        // Constructors are not inherited. Student needs its own constructor
        // and has to call a Person constructor via super(...).
        super(name, password);
        this.nickname = nickname; // package-private, but same package -> OK
        this.studentId = studentId;
    }

    @Override
    public String describe() {
        // name:     protected                     -> OK
        // nickname: package-private, same package -> OK
        // password: private                       -> NOT accessible:
        //   return name + password;
        //     -> error: password has private access in Person
        //   maskedPassword();
        //     -> error: cannot find symbol (private methods are not inherited)
        return "Student " + name + " aka '" + nickname + "' (" + studentId + ")";
    }

    // A final method cannot be overridden:
    // @Override
    // public String getName() { return "someone else"; }
    //   -> error: getName() in Student cannot override getName() in Person
    //             overridden method is final
}
