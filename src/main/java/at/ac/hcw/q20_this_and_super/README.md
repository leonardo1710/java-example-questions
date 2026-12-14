# Question 20

> Was bedeutet this() und super() in einem Konstruktor? Können sie gemeinsam verwendet werden? Kann ein Konstruktor öfters als einmal für ein Objekt aufgerufen werden?

**`this(...)`** ruft einen **anderen Konstruktor derselben Klasse** auf (Constructor Chaining). Dadurch muss die Initialisierung nur in einem Konstruktor stehen und wird nicht dupliziert. In [`Person`](Person.java) ruft `Person(String)` mit `this(name, 0)` den Konstruktor `Person(String, int)` auf.

**`super(...)`** ruft einen **Konstruktor der Superklasse** auf, damit der geerbte Teil des Objekts initialisiert wird. Steht in einem Konstruktor weder `this(...)` noch `super(...)`, fügt der Compiler automatisch `super()` ein.

**Gemeinsam: Nein**, nicht im selben Konstruktor. Ein Konstruktor darf nur **einen** expliziten Konstruktoraufruf enthalten (`redundant explicit constructor invocation`). Indirekt werden aber beide verwendet. Ein Konstruktor ruft mit `this(...)` einen anderen auf, und dieser ruft dann `super(...)` auf. Jede Kette von `this(...)`-Aufrufen endet bei einem Konstruktor mit `super(...)`:

```
new Student("Clara", "S-2")
  Student(String, String)  --this(...)-->  Student(String, int, String)  --super(...)-->  Person(String, int)
```

Eine Kette, die sich im Kreis dreht (z.B. `this()` im selben Konstruktor), ist ein Compile-Fehler (`recursive constructor invocation`).

**Neu seit Java 25 (Flexible Constructor Bodies)**: Früher musste `this(...)` bzw. `super(...)` die **erste Anweisung** im Konstruktor sein. Jetzt dürfen davor Anweisungen stehen, solange sie das noch nicht fertige Objekt nicht verwenden (keine Felder lesen, keine Instanzmethoden aufrufen). Erlaubt ist nur, Felder der eigenen Klasse zu initialisieren. Das ist nützlich, um Argumente zu prüfen, bevor die Superklasse initialisiert wird. [`Student`](Student.java) prüft so die `studentId` vor `super(name, age)`.

**Mehrfach aufrufen: Nein.** Ein Konstruktor wird **genau einmal pro Objekt** ausgeführt, beim Erzeugen mit `new`. Man kann ihn nicht wie eine Methode auf einem bestehenden Objekt aufrufen. Jedes weitere `new` erzeugt ein **neues** Objekt. Will man ein Objekt "zurücksetzen", braucht man dafür eine eigene Methode.

Ausführen: [`Main`](Main.java)
