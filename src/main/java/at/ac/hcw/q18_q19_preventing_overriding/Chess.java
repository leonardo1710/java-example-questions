package at.ac.hcw.q18_q19_preventing_overriding;

/** Question 18. Tries to override every method of Game. Only the normal ones really get overridden. */
public class Chess extends Game {

    @Override
    protected String title() {
        return "Chess";
    }

    @Override
    protected void start() {
        System.out.println("  white moves first");
    }

    // final
    // @Override
    // public void play() { }
    //   -> error: play() in Chess cannot override play() in Game
    //             overridden method is final

    /** private in Game, so this is NOT an override but a new method with the same name. */
    public String checkSetup() {
        return "setup checked by Chess";
    }

    /** static in Game, so this HIDES Game.rules() instead of overriding it. */
    public static String rules() {
        return "chess rules";
    }
}
