# Question 18

> Welche Modifiers für Methoden gibt es, die ein überschreiben der Methode unterbinden?

| Modifier | Warum nicht überschreibbar? |
|---|---|
| `final` | Die Methode wird vererbt und kann aufgerufen werden, das Überschreiben ist aber explizit verboten (Compile-Fehler). |
| `private` | Die Methode wird gar nicht vererbt. Eine Methode mit gleichem Namen in der Subklasse ist eine neue, unabhängige Methode. |
| `static` | Statische Methoden gehören zur Klasse. Eine gleichnamige statische Methode in der Subklasse verdeckt sie nur (Method Hiding, siehe Question 3 und 9/16). |

Zusätzlich verhindert eine **`final` Klasse**, dass überhaupt eine Subklasse entsteht. Damit kann keine ihrer Methoden überschrieben werden ([`TicTacToe`](TicTacToe.java)).

In [`Game`](Game.java) ist `play()` `final`. So ist der Ablauf eines Spiels für alle Subklassen festgelegt, nur die einzelnen Schritte `title()` und `start()` dürfen überschrieben werden. In der Ausgabe sieht man, dass `play()` auf einem [`Chess`](Chess.java) Objekt die überschriebenen Methoden von `Chess` aufruft, aber das private `checkSetup()` aus `Game` verwendet.

# Question 19

> Kann eine Subklasse von einer Klasse mit einem „private“ Konstruktor erstellt werden? Kann eine Klasse private deklariert werden?

**Private Konstruktor**: Von außerhalb der Klasse ist **keine Subklasse möglich**. Jeder Konstruktor einer Subklasse muss (explizit oder implizit) mit `super(...)` einen Konstruktor der Superklasse aufrufen. Ist dieser `private`, ist er nicht sichtbar und es gibt einen Compile-Fehler (`MathUtils() has private access in MathUtils`). Hat die Klasse zusätzlich einen nicht-privaten Konstruktor, kann die Subklasse diesen verwenden.

Typische Verwendung von privaten Konstruktoren:

- **Utility-Klassen** mit nur statischen Methoden, von denen keine Objekte erzeugt werden sollen ([`MathUtils`](MathUtils.java), im JDK z.B. `Math`)
- **Singleton**, bei dem es nur ein Objekt geben darf, das über eine statische Methode geliefert wird
- **Factory-Methoden**, die statt `new` verwendet werden sollen

**Ausnahme**: Nested Classes stehen innerhalb der Klasse und dürfen deshalb den privaten Konstruktor aufrufen. In [`Shape`](Shape.java) sind `Circle` und `Square` die einzigen Subklassen, die es je geben kann. Seit Java 17 erreicht man das sauberer mit `sealed` Klassen.

**Private Klasse**: Eine **Top-Level-Klasse** kann **nicht** `private` sein (`modifier private not allowed here`). Erlaubt sind dort nur `public` oder package-private. Eine **Nested Class** kann dagegen `private` sein. Sie ist dann nur innerhalb der äußeren Klasse sichtbar und versteckt ein internes Detail. In [`ShoppingCart`](ShoppingCart.java) ist `Item` privat, Code außerhalb kann den Typ nicht einmal verwenden.

Ausführen: [`Main`](Main.java)
