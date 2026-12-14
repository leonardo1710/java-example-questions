package at.ac.hcw.q18_q19_preventing_overriding;

/**
 * Question 19. Utility class with a private constructor.
 * Nobody outside this class can create an object or a subclass.
 * (In real code such a class is usually also final. It is not final here,
 * so the compiler error below is really caused by the private constructor.)
 */
public class MathUtils {

    private MathUtils() {
        // no objects needed, the class only has static methods
    }

    public static int square(int x) {
        return x * x;
    }
}

// class MoreMathUtils extends MathUtils { }
//   -> error: MathUtils() has private access in MathUtils
//   Every subclass constructor must call a superclass constructor via super(),
//   but the only one is private.
