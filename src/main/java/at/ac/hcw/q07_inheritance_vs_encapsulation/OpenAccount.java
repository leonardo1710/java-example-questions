package at.ac.hcw.q07_inheritance_vs_encapsulation;

/** Counterexample WITHOUT encapsulation. Anyone can write to the field directly. */
public class OpenAccount {

    public String owner;
    public double balance; // public, so nothing protects its value

    public OpenAccount(String owner) {
        this.owner = owner;
    }

    @Override
    public String toString() {
        return "OpenAccount[" + owner + ", balance " + balance + "]";
    }
}
