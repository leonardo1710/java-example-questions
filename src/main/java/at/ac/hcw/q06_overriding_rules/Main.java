package at.ac.hcw.q06_overriding_rules;

import java.io.FileNotFoundException;
import java.io.IOException;

/** Question 6: rules for overriding methods. Most rules are checked by the compiler, see Report. */
public class Main {

    public static void main(String[] args) {
        Report report = new Report("Q4 numbers");
        Document doc = report; // same object, declared type Document

        System.out.println("=== 1. Wider access and super.format() ===");
        System.out.println("  " + doc.format());

        System.out.println();
        System.out.println("=== 2. Covariant return type ===");
        Number pagesViaDocument = doc.pageCount();  // declared type Document -> Number
        Integer pagesViaReport = report.pageCount(); // declared type Report   -> Integer
        System.out.println("  doc.pageCount()    -> " + pagesViaDocument);
        System.out.println("  report.pageCount() -> " + pagesViaReport);

        System.out.println();
        System.out.println("=== 3. Checked exceptions: the caller only knows the declared type ===");
        // Through a Document reference the compiler expects IOException.
        // That is exactly why an override must not throw anything broader.
        System.out.println("doc.save() must be wrapped in catch (IOException e)");
        try {
            doc.save();
        } catch (IOException e) {
            System.out.println("  handled " + e);
        }
        // Through a Report reference catching FileNotFoundException is enough.
        System.out.println("report.save() only needs catch (FileNotFoundException e)");
        try {
            report.save();
        } catch (FileNotFoundException e) {
            System.out.println("  handled " + e);
        }

        System.out.println();
        System.out.println("=== 4. Unchecked exceptions are allowed in overrides ===");
        try {
            doc.print();
        } catch (IllegalStateException e) {
            System.out.println("  caught IllegalStateException: " + e.getMessage());
        }
        report.finish();
        doc.print();

        System.out.println();
        System.out.println("=== 5. final method is inherited, but not overridden ===");
        System.out.println("  doc.id() -> " + doc.id());

        System.out.println();
        System.out.println("=== 6. private methods are not overridden ===");
        System.out.println("  report.secret()       -> " + report.secret());
        System.out.println("  report.revealSecret() -> " + report.revealSecret() + "  (Document's private method runs)");
    }
}
