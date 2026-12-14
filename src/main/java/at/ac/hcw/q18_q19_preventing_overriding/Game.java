package at.ac.hcw.q18_q19_preventing_overriding;

/** Question 18. Each method uses a different modifier that prevents overriding. */
public class Game {

    /**
     * final. Subclasses inherit play() but cannot override it.
     * So the order of the steps is the same for every game, only the steps themselves can change.
     */
    public final void play() {
        System.out.println("  " + title() + " (" + checkSetup() + ")");
        start();
    }

    /** Normal method, may be overridden. */
    protected String title() {
        return "Game";
    }

    /** Normal method, may be overridden. */
    protected void start() {
        System.out.println("  starting a generic game");
    }

    /** private. Not inherited, so it cannot be overridden. play() always calls this version. */
    private String checkSetup() {
        return "setup checked by Game";
    }

    /** static. Can only be hidden, not overridden. */
    public static String rules() {
        return "general game rules";
    }
}
