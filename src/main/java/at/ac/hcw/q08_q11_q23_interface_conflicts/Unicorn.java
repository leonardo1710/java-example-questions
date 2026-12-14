package at.ac.hcw.q08_q11_q23_interface_conflicts;

/**
 * Implements Animal and Horse, which both have a default sound().
 * This is NOT a conflict, because Horse extends Animal and is therefore more specific.
 * The more specific interface wins, so Unicorn gets Horse's sound() without overriding.
 *
 * Listing Animal is redundant (Horse already extends it) and the IDE warns about it.
 * It is written here on purpose to make both defaults visible.
 */
public class Unicorn implements Animal, Horse {
}
