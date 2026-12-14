package at.ac.hcw.q18_q19_preventing_overriding;

import java.util.List;

/** Questions 18 and 19: preventing overriding and subclassing. */
public class Main {

    public static void main(String[] args) {
        System.out.println("=== 1. Question 18: final, private and static methods are not overridden ===");
        Game game = new Chess();
        // play() is final and comes from Game. Inside it, title() and start() are overridden,
        // but the private checkSetup() of Game is used, not the one from Chess.
        game.play();
        System.out.println("  Game.rules()  -> " + Game.rules());
        System.out.println("  Chess.rules() -> " + Chess.rules() + "  (hidden, not overridden, see question 9/16)");

        System.out.println();
        System.out.println("=== 2. Question 18: final class, no subclass possible ===");
        new TicTacToe().play();

        System.out.println();
        System.out.println("=== 3. Question 19: private constructor prevents objects and subclasses ===");
        System.out.println("  MathUtils.square(7) -> " + MathUtils.square(7));
        // new MathUtils();
        //   -> error: MathUtils() has private access in MathUtils

        System.out.println();
        System.out.println("=== 4. Question 19: nested classes CAN extend a class with private constructor ===");
        List<Shape> shapes = List.of(new Shape.Circle(1), new Shape.Square(2));
        for (Shape s : shapes) {
            System.out.println("  " + s.getClass().getSimpleName() + " area -> " + Math.round(s.area() * 100) / 100.0);
        }

        System.out.println();
        System.out.println("=== 5. Question 19: private nested class ===");
        ShoppingCart cart = new ShoppingCart();
        cart.add("Book", 20);
        cart.add("Pen", 2.5);
        System.out.println("  cart contains " + cart.itemNames() + ", total " + cart.total());
        // ShoppingCart.Item item;
        //   -> error: Item has private access in ShoppingCart
    }
}
