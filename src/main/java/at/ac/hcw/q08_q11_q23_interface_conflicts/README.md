# Question 8

> Was passiert, wenn eine Klasse zwei Interfaces implementiert, die beide dieselbe Methode mit dem gleichen Namen und Signatur haben?

Das ist prinzipiell kein Problem, weil die Klasse die Methode **einmal** implementiert und damit beide Interfaces gleichzeitig erfüllt. Ein Interface verlangt nur, dass es eine Methode mit dieser Signatur gibt. 

[`Smartphone`](Smartphone.java) implementiert [`Camera`](Camera.java) und [`Phone`](Phone.java), die beide `void turnOn()` deklarieren. Egal ob das Objekt als `Camera` oder als `Phone` verwendet wird, es läuft immer dieselbe Methode.

Sonderfälle:

- **Unterschiedliche Return-Typen**, die nicht zueinander passen (z.B. `void` und `boolean`): Keine Methode kann beide Interfaces erfüllen. Es gäbe einen Compile-Fehler (`types Radio and Camera are incompatible`).
- **Gleicher Name, aber andere Parameter**: Das sind zwei verschiedene Methoden (Overloading). Die Klasse muss beide implementieren.
- **Beide Methoden sind `default` Methoden**: Dann muss die Klasse die Methode überschreiben (siehe unten Question 23).

# Question 11

> Was ist das „Diamond“ Problem (a.k.a deadly diamond of death)? Wieso kann es in Java nicht auftreten?

Das Diamond Problem entsteht bei **Mehrfachvererbung von Klassen** (z.B. in C++):

```
        A          A hat eine Methode m() und ein Feld x
       / \
      B   C        B und C erben von A und überschreiben m()
       \ /
        D          D erbt von B und C
```

Ruft man `m()` auf einem `D` auf, ist nicht klar, ob die Version aus `B` oder aus `C` gemeint ist. Außerdem stellt sich die Frage, ob `D` das Feld `x` einmal oder zweimal enthält.

In Java kann das nicht auftreten, weil:

1. **Klassen nur Einfachvererbung** haben. Eine Klasse hat genau eine Superklasse.
2. **Interfaces keinen Zustand** (keine Instanzvariablen) haben. Es kann also kein Feld doppelt geerbt werden.
3. Seit Java 8 können Interfaces mit `default` Methoden zwar Verhalten mitbringen. Bei einem Konflikt entscheidet Java aber **nicht stillschweigend**, sondern der **Compiler** erzwingt eine eindeutige Lösung.

# Question 23

> Wozu dienen default Methoden in Interfaces? Was passiert, wenn eine Klasse zwei Interfaces implementiert, die beide dieselbe default Methode besitzen?

**Default Methoden** (seit Java 8) sind Methoden mit Implementierung in einem Interface, gekennzeichnet mit dem Keyword `default`.

Das dient der **Weiterentwicklung von Interfaces**, ohne bestehende Implementierungen zu "brechen". Fügt man einem Interface eine neue abstrakte Methode hinzu, kompiliert keine einzige implementierende Klasse mehr. Eine `default` Methode bringt dagegen eine Implementierung mit, die alle Klassen automatisch erben. 

Im Beispiel wurde [`Shape`](Shape.java) später um `describe()` erweitert. [`Circle`](Circle.java) kompiliert weiterhin unverändert und verwendet die `default` Methode. [`Square`](Square.java) überschreibt sie wie jede andere Methode.

**Zwei Interfaces mit derselben `default` Methode**: Die Klasse **muss** die Methode überschreiben, sonst gibt es einen Compile-Fehler:

```
error: types Bird and Horse are incompatible;
  class Pegasus inherits unrelated defaults for sound() from types Bird and Horse
```

In der überschreibenden Methode kann man mit **`InterfaceName.super.methode()`** gezielt die `default` Methode eines bestimmten Interfaces aufrufen. [`Pegasus`](Pegasus.java) kombiniert so beide Varianten: `Bird.super.sound() + " + " + Horse.super.sound()`.

Ausführen: [`Main`](Main.java)
