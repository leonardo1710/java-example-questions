# Question 3

> Was passiert, wenn eine Subklasse eine Instanzvariable mit demselben Namen, wie die Superklasse hat? Werden statische Members (Variablen und Methoden) ebenfalls vererbt?

Deklariert eine Subklasse eine Instanzvariable mit demselben Namen, wird die Variable der Superklasse **verdeckt** (**Field Hiding**). Sie wird nicht überschrieben. Ein Objekt der Subklasse enthält dann **zwei** Variablen mit diesem Namen. Der Typ der beiden Variablen muss dabei nicht gleich sein.

- In der Subklasse meint `sound` bzw. `this.sound` die eigene Variable, `super.sound` die der Superklasse.
- Felder sind **nicht polymorph**. Welche Variable verwendet wird, entscheidet der **deklarierte Typ** der Referenz zur Compile-Zeit, nicht das Objekt zur Laufzeit. Bei `Animal animalRef = new Dog()` liefert `animalRef.sound` den Wert aus [`Animal`](Animal.java).
- Methoden, die nur in der Superklasse definiert sind, sehen immer die Variable der Superklasse (`dog.getSound()` liefert den Wert aus `Animal`).
- Im Gegensatz dazu sind überschriebene Instanzmethoden polymorph. `animalRef.describe()` ruft die Methode aus [`Dog`](Dog.java) auf.

Generell ist Field Hiding meist ein Fehler im Design und sollte vermieden werden. Mit `private` Feldern und Getter-Methoden tritt das Problem nicht auf.

**Statische Members werden ebenfalls vererbt**, sofern sie nicht `private` sind:

- **Statische Variablen** können über die Subklasse angesprochen werden (`Dog.count`). Es gibt aber nur **eine** Variable, die sich Superklasse und alle Subklassen teilen. Eine Änderung über `Dog.count` ändert auch `Animal.count`.
- **Statische Methoden** können über die Subklasse aufgerufen werden (`Dog.kingdom()`). Sie können aber **nicht überschrieben**, sondern nur **verdeckt** werden (**Method Hiding**). Welche Methode aufgerufen wird, entscheidet wie bei Feldern der deklarierte Typ zur Compile-Zeit. `@Override` ist bei statischen Methoden nicht erlaubt.

Ausführen: [`Main`](Main.java)
