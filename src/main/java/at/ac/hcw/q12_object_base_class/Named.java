package at.ac.hcw.q12_object_base_class;

/**
 * Interfaces do NOT extend Object. But the compiler treats every interface as if it
 * declared the public methods of Object, so toString() etc. can be called on a Named reference.
 */
public interface Named {

    String name();

    // An interface cannot provide its own default version of an Object method:
    // default String toString() { return name(); }
    //   -> error: default method toString in interface Named overrides a member of java.lang.Object
}
