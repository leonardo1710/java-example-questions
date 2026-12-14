package at.ac.hcw.q06_overriding_rules;

import java.io.FileNotFoundException;

/** Subclass. Each legal override is followed by the illegal variant as a comment. */
public class Report extends Document {

    private boolean finished = false;

    public Report(String title) {
        super(title);
    }

    public void finish() {
        finished = true;
    }

    // --- Rule: access may stay the same or get wider, never narrower ---

    /** protected -> public is allowed. Also shows super.method() to reuse the old behaviour. */
    @Override
    public String format() {
        return "[Report] " + super.format();
    }

    // @Override
    // String format() { ... }   // package-private is narrower than protected
    //   -> error: format() in Report cannot override format() in Document
    //             attempting to assign weaker access privileges; was protected

    // --- Rule: return type must be the same or a subtype (covariant, see question 5) ---

    @Override
    public Integer pageCount() {
        return 12;
    }

    // @Override
    // public Object pageCount() { ... }
    //   -> error: pageCount() in Report cannot override pageCount() in Document
    //             return type Object is not compatible with Number

    // --- Rule: no new or broader checked exceptions ---

    /** FileNotFoundException is a subclass of IOException, so this is allowed (no throws at all would be too). */
    @Override
    public void save() throws FileNotFoundException {
        System.out.println("  Report.save()");
    }

    // @Override
    // public void save() throws Exception { ... }
    //   -> error: save() in Report cannot override save() in Document
    //             overridden method does not throw Exception

    // --- Rule: unchecked exceptions are always allowed ---

    /** Document.print() declares no exceptions, but an unchecked one is fine. */
    @Override
    public void print() {
        if (!finished) {
            throw new IllegalStateException("report '" + title + "' is not finished yet");
        }
        System.out.println("  Report.print() -> " + format());
    }

    // A checked exception is NOT allowed here, because Document.print() declares none:
    // @Override
    // public void print() throws java.io.IOException { ... }
    //   -> error: print() in Report cannot override print() in Document
    //             overridden method does not throw IOException

    // --- Rule: final methods cannot be overridden ---

    // @Override
    // public String id() { ... }
    //   -> error: id() in Report cannot override id() in Document
    //             overridden method is final

    // --- Rule: private methods are not inherited, so they cannot be overridden ---

    /**
     * NOT an override. Document.secret() is private, so this is a completely new
     * method that only has the same name. With @Override the compiler would report
     *   -> error: method does not override or implement a method from a supertype
     */
    public String secret() {
        return "Report's secret";
    }
}
