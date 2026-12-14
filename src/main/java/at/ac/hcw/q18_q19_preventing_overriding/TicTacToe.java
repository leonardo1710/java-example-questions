package at.ac.hcw.q18_q19_preventing_overriding;

/**
 * Question 18. A final class cannot be extended at all,
 * so none of its methods can ever be overridden.
 */
public final class TicTacToe extends Game {

    @Override
    protected String title() {
        return "TicTacToe";
    }
}

// class SuperTicTacToe extends TicTacToe { }
//   -> error: cannot inherit from final TicTacToe
