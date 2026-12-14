package at.ac.hcw.q06_overriding_rules;

import java.io.IOException;

/** Superclass. Every method shows the starting point for one overriding rule. */
public class Document {

    protected final String title;

    public Document(String title) {
        this.title = title;
    }

    /** Access rule. protected here, Report widens it to public. */
    protected String format() {
        return "Document '" + title + "'";
    }

    /** Return type rule. Number here, Report returns the subtype Integer. */
    public Number pageCount() {
        return 1;
    }

    /** Checked exception rule. Overrides may throw IOException, a subclass of it, or nothing. */
    public void save() throws IOException {
        System.out.println("  Document.save()");
    }

    /** Declares no checked exception. Overrides may only add unchecked exceptions. */
    public void print() {
        System.out.println("  Document.print() -> " + format());
    }

    /** final rule. Cannot be overridden. */
    public final String id() {
        return "DOC-" + title;
    }

    /** private rule. Not inherited, so it cannot be overridden. */
    private String secret() {
        return "Document's secret";
    }

    /** Always calls Document's private secret(), even on a Report object. */
    public String revealSecret() {
        return secret();
    }
}
