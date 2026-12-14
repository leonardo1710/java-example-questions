# Question 4

> Was ist der Unterschied zwischen „Überladen“ (Overloading) und „Überschreiben“ (Overriding) von Methoden? Wie kann man vermeiden, dass eine Methode versehentlich überladen anstatt überschrieben wird?

| | Overloading (Überladen) | Overriding (Überschreiben) |
|---|---|---|
| Wo? | In derselben Klasse oder in einer Subklasse | Nur in einer Subklasse |
| Methodenname | gleich | gleich |
| Parameterliste | **muss sich unterscheiden** (Anzahl, Typ oder Reihenfolge) | **muss gleich sein** |
| Return-Typ | beliebig, reicht allein aber nicht zur Unterscheidung | gleich oder ein Subtyp (kovariant) |
| Entscheidung, welche Methode läuft | zur **Compile-Zeit** anhand der deklarierten Typen der Argumente (Static Binding) | zur **Laufzeit** anhand des tatsächlichen Objekts (Dynamic Binding) |
| Zweck | dieselbe Operation für verschiedene Parameter anbieten | geerbtes Verhalten in der Subklasse ändern |

**Overloading**: [`Printer`](Printer.java) hat mehrere `print`-Methoden. Bei `Object hidden = "text"; printer.print(hidden)` wird `print(Object)` aufgerufen, obwohl das Objekt ein `String` ist. Es entscheidet der deklarierte Typ.

**Overriding**: [`GermanGreeter`](GermanGreeter.java) überschreibt `greet(String)` aus [`Greeter`](Greeter.java). Bei `Greeter german = new GermanGreeter()` wird trotzdem die Methode aus `GermanGreeter` ausgeführt. Zusätzlich überlädt `GermanGreeter` die Methode mit `greet(String, String)`.

**Versehentliches Überladen** passiert, wenn sich die Parameterliste ungewollt unterscheidet. Das klassische Beispiel ist `equals(BrokenPoint other)` statt `equals(Object obj)` in [`BrokenPoint`](BrokenPoint.java). Die Methode überschreibt `Object.equals` nicht, sondern überlädt sie. Dadurch funktioniert sie nur, wenn der deklarierte Typ zufällig passt. `List.contains()` ruft `equals(Object)` auf und findet das Objekt deshalb nicht.

Vermeiden lässt sich das mit der Annotation **`@Override`**. Sie sagt dem Compiler, dass die Methode eine Methode der Superklasse (oder eines Interfaces) überschreiben soll. Ist das nicht der Fall, gibt es einen Compile-Fehler:

```
error: method does not override or implement a method from a supertype
```

`@Override` sollte deshalb bei jeder überschreibenden Methode verwendet werden (siehe [`Point`](Point.java)).

Ausführen: [`Main`](Main.java)
