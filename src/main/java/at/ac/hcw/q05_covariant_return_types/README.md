# Question 5

> Was ist ein kovarianter Return Datentyp? Was bedeutet es in Zusammenhang mit überschreiben einer Methode in einer Subklasse?

Ein **kovarianter Return-Typ** bedeutet, dass eine überschreibende Methode einen **spezielleren Return-Typ** haben darf als die Methode der Superklasse. Der neue Return-Typ muss ein **Subtyp** des ursprünglichen Return-Typs sein. "Kovariant" heißt, dass sich der Return-Typ in dieselbe Richtung wie die Klassenhierarchie verändert. Die Subklasse ([`DogShelter`](DogShelter.java)) liefert auch den spezielleren Typ ([`Dog`](Dog.java)).

```java
class AnimalShelter { Animal adopt() { ... } }
class DogShelter extends AnimalShelter {
    @Override
    Dog adopt() { ... }   // Dog ist Subtyp von Animal -> erlaubt
}
```

Der Vorteil ist, dass man bei einem konkreten Typ **keinen Cast** braucht. `Dog dog = dogShelter.adopt();` funktioniert direkt und `dog.bark()` kann aufgerufen werden. Ohne Kovarianz müsste man `(Dog) dogShelter.adopt()` schreiben.

Wichtig:

- Über eine Referenz vom Typ der Superklasse (`AnimalShelter shelterRef = dogShelter`) wird zur Laufzeit zwar `DogShelter.adopt()` ausgeführt, der Compiler kennt aber nur den Return-Typ `Animal`.
- Kovarianz gilt nur für **Referenztypen**. Bei primitiven Typen muss der Return-Typ exakt gleich sein (`int` kann nicht zu `long` werden).
- Ein Return-Typ, der kein Subtyp ist (z.B. `String` statt `Animal`), führt zu einem Compile-Fehler.

Ein Beispiel aus dem JDK ist `clone()`. In `Object` liefert es `Object`, in eigenen Klassen kann es den eigenen Typ zurückgeben (siehe [`Sheep`](Sheep.java)).

Ausführen: [`Main`](Main.java)
