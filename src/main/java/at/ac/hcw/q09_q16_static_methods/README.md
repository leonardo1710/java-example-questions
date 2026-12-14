# Question 9

> Kann eine Instanzmethode einer Subklasse eine statische Methode der Superklasse überschreiben? Kann eine statische Methode einer Subklasse eine Instanzmethode einer Superklasse überschreiben?

**Nein, in beide Richtungen nicht.** Beides führt zu einem Compile-Fehler (siehe Kommentare in [`ScientificCalculator`](ScientificCalculator.java)):

| Superklasse | Subklasse | Compile-Fehler |
|---|---|---|
| `static String info()` | `String info()` | `overridden method is static` |
| `String mode()` | `static String mode()` | `overriding method is static` |

Der Grund ist, dass statische Methoden und Instanzmethoden unterschiedlich aufgerufen werden. Statische Methoden gehören zur Klasse und werden zur Compile-Zeit anhand des deklarierten Typs ausgewählt (Static Binding). Instanzmethoden gehören zum Objekt und werden zur Laufzeit anhand des tatsächlichen Objekts ausgewählt (Dynamic Binding). Eine Methode kann nicht gleichzeitig beides sein, daher kann die eine Art die andere nicht ersetzen.

Will man in der Subklasse eine solche Methode haben, muss sie einen anderen Namen oder eine andere Parameterliste (Overloading) bekommen.

# Question 16

> Können statische Methoden überladen werden? Können statische Methoden überschrieben werden? Kann eine statische Methode einer Superklasse von einer statischen Methode einer Subklasse aufgerufen werden?

**Überladen: Ja.** Statische Methoden können wie Instanzmethoden überladen werden, also gleicher Name mit anderer Parameterliste. [`Calculator`](Calculator.java) hat drei `add`-Methoden, und `ScientificCalculator` fügt eine vierte hinzu.

**Überschreiben: Nein.** Eine statische Methode mit derselben Signatur in der Subklasse **verdeckt** die Methode der Superklasse nur (**Method Hiding**, siehe auch Question 3). Der Unterschied zeigt sich bei einer Referenz vom Typ der Superklasse:

```java
Calculator calcRef = new ScientificCalculator();
calcRef.name();      // "Calculator"           -> deklarierter Typ entscheidet (static)
calcRef.describe();  // "scientific calculator" -> Objekt entscheidet (überschrieben)
```

`@Override` ist bei statischen Methoden nicht erlaubt.

**Aufrufen: Ja.** Eine statische Methode der Subklasse kann statische Methoden der Superklasse aufrufen (siehe `fullVersion()`):

- Mit dem Klassennamen `Calculator.version()`. Das funktioniert immer, auch wenn die Methode verdeckt ist.
- Ohne Klassennamen `version()`, weil statische Methoden vererbt werden. Ist die Methode in der Subklasse verdeckt, wird allerdings die Version der Subklasse aufgerufen.
- **Nicht** mit `super.version()`. `super` bezieht sich auf das aktuelle Objekt, und in einer statischen Methode gibt es kein Objekt.

Ausführen: [`Main`](Main.java)
