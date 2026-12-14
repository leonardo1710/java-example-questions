# Question 12

> Was ist die Basisklasse von allen Java Klassen? Welches Verhalten wird dadurch von allen Klassen geerbt? Erben Interfaces auch von dieser Basisklasse?

Die Basisklasse aller Klassen ist **`java.lang.Object`**. Hat eine Klasse kein `extends`, erbt sie implizit von `Object` ([`Person`](Person.java)). Hat sie ein `extends`, erbt sie indirekt über die Superklasse(n) von `Object`. Auch Arrays sind Objekte. Deshalb kann eine Variable vom Typ `Object` jedes Objekt aufnehmen.

Geerbtes Verhalten:

| Methode | Standardverhalten in `Object` | Überschreiben? |
|---|---|---|
| `toString()` | `Klassenname@HashCode` (hexadezimal) | oft sinnvoll, für lesbare Ausgabe |
| `equals(Object)` | Vergleich der Referenzen (`==`) | wenn Objekte inhaltlich verglichen werden sollen |
| `hashCode()` | Zahl, die meist aus der Identität des Objekts abgeleitet ist | **immer gemeinsam mit `equals()`** |
| `getClass()` | liefert die Laufzeitklasse des Objekts | nein, ist `final` |
| `clone()` | flache Kopie (nur mit `Cloneable`, ist `protected`) | selten (siehe Question 5) |
| `wait()`, `notify()`, `notifyAll()` | Synchronisation von Threads | nein, sind `final` |
| `finalize()` | wurde vor dem Garbage Collector aufgerufen | **deprecated**, nicht mehr verwenden |

[`Book`](Book.java) überschreibt `toString()`, `equals()` und `hashCode()`. Zwei Bücher mit derselben ISBN sind dadurch gleich, und ein `HashSet` speichert sie nur einmal. Bei `Person` (nichts überschrieben) sind zwei Objekte mit gleichem Namen trotzdem verschieden.

**Interfaces erben nicht von `Object`**. `Named.class.getSuperclass()` liefert `null`. Der Compiler behandelt aber jedes Interface so, als hätte es die `public` Methoden von `Object` deklariert. Deshalb kann man z.B. `toString()` oder `equals()` auch auf einer Referenz vom Typ [`Named`](Named.java) aufrufen. Das ist sicher, weil jedes Objekt, das ein Interface implementiert, ein `Object` ist. Ein Interface darf aber keine `default` Methode für `toString()`, `equals()` oder `hashCode()` definieren (Compile-Fehler).

Ausführen: [`Main`](Main.java)
