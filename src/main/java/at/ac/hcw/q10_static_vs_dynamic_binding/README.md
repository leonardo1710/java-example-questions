# Question 10

> Was bedeutet „Static“ and „Dynamic Binding“ in Java? Wo werden die beiden Varianten eingesetzt in Java?

**Binding** bezeichnet die Zuordnung eines Methodenaufrufs (oder Feldzugriffs) zu der Implementierung, die tatsächlich ausgeführt wird.

**Static Binding** (auch Early Binding) passiert zur **Compile-Zeit**. Der Compiler legt anhand des **deklarierten Typs** der Referenz fest, was aufgerufen wird. Das Objekt zur Laufzeit spielt keine Rolle.

**Dynamic Binding** (auch Late Binding) passiert zur **Laufzeit**. Die JVM schaut, welchen **tatsächlichen Typ** das Objekt hat, und führt die Methode dieser Klasse aus. Das ist die Grundlage für Polymorphismus.

| Static Binding | Dynamic Binding |
|---|---|
| `static` Methoden | überschriebene Instanzmethoden |
| `private` Methoden | |
| `final` Methoden (können nicht überschrieben werden, das Ergebnis steht also fest) | |
| Konstruktoren | |
| Felder (auch verdeckte, siehe Question 3) | |
| Auswahl zwischen **überladenen** Methoden (siehe Question 4) | |

Also wird alles statisch gebunden, das nicht überschrieben werden kann. Dynamisch gebunden werden nur Instanzmethoden, die eine Subklasse überschreiben kann.

Mit `Animal animal = new Dog()` ([`Animal`](Animal.java), [`Dog`](Dog.java)) zeigt [`Main`](Main.java):

- `animal.sound()` liefert `Woof`, weil die Methode überschrieben ist (dynamisch).
- `animal.category()` und `animal.name` liefern die Werte aus `Animal` (statisch).
- In `describe()` (definiert in `Animal`) wird `sound()` dynamisch gebunden, das private `secret()` und das Feld `name` aber statisch.

Besonders interessantes Beispiel ist das Zusammenspiel bei [`Vet`](Vet.java). `vet.treat(animal)` ruft `treat(Animal)` auf und nicht `treat(Dog)`, weil die Auswahl der **überladenen** Methode statisch über den deklarierten Typ `Animal` passiert. Innerhalb dieser Methode wird `animal.sound()` aber dynamisch gebunden und liefert trotzdem `Woof`:

```
vet.treat(animal) -> treat(Animal) for an animal that says Woof
```

Ausführen: [`Main`](Main.java)
