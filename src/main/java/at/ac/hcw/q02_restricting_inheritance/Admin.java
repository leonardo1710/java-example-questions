package at.ac.hcw.q02_restricting_inheritance;

/** final class: Admin itself extends Person, but nobody can extend Admin. */
public final class Admin extends Person {

    public Admin(String name, String password) {
        super(name, password);
    }

    @Override
    public String describe() {
        return "Admin " + name;
    }
}

// class SuperAdmin extends Admin { }
//   -> error: cannot inherit from final Admin
