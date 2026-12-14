# Question 22

> Was versteht man unter einer Methodenreferenz in Java?

Eine **Methodenreferenz** (seit Java 8) ist eine Kurzschreibweise für einen Lambda-Ausdruck, der **nur eine bereits existierende Methode aufruft**. Statt die Methode aufzurufen, verweist man mit `::` auf sie. Wie ein Lambda kann eine Methodenreferenz überall verwendet werden, wo ein **Functional Interface** erwartet wird (ein Interface mit genau einer abstrakten Methode, z.B. `Comparator`, `Function`, `Supplier`). Die referenzierte Methode muss dabei zu Parametern und Return-Typ dieser abstrakten Methode passen.

Das gleiche Verhalten in drei Schreibweisen:

```java
// anonyme Klasse (siehe Question 24)
new Comparator<Person>() {
    public int compare(Person a, Person b) { return Person.compareByAge(a, b); }
};
// Lambda
(a, b) -> Person.compareByAge(a, b)
// Methodenreferenz
Person::compareByAge
```

Es gibt **vier Arten**:

| Art | Syntax | Beispiel | entspricht dem Lambda |
|---|---|---|---|
| Statische Methode | `Klasse::statischeMethode` | `Integer::parseInt` | `s -> Integer.parseInt(s)` |
| Instanzmethode eines **bestimmten** Objekts | `objekt::methode` | `System.out::println` | `s -> System.out.println(s)` |
| Instanzmethode eines **beliebigen** Objekts eines Typs | `Klasse::instanzMethode` | `String::toUpperCase` | `s -> s.toUpperCase()` |
| Konstruktor | `Klasse::new` | `Person::new` | `name -> new Person(name)` |

Der Unterschied zwischen Art 2 und 3: Bei `objekt::methode` steht das Objekt schon fest (z.B. `greeter::greet`). Bei `Klasse::instanzMethode` wird der **erste Parameter** zum Objekt, auf dem die Methode aufgerufen wird. Bei `String::compareToIgnoreCase` wird z.B. `(a, b) -> a.compareToIgnoreCase(b)` daraus.

Vorteil: Der Code wird kürzer und lesbarer, weil der Name der Methode direkt sagt, was passiert.

Ausführen: [`Main`](Main.java)
