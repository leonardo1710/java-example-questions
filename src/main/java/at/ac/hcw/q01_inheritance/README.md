# Question 1

> Wie ist Vererbung in Java umgesetzt? Welche Möglichkeiten gibt es zur Verwendung von Vererbung?

Vererbung wird in Java mit dem Keyword `extends` umgesetzt. Eine Subklasse übernimmt die (nicht-privaten) Instanzvariablen und Methoden ihrer Superklasse. Sie kann diese weiterverwenden, um neue Members erweitern und geerbte Methoden überschreiben (`@Override`). Mit `super` greift die Subklasse auf Konstruktor und Methoden der Superklasse zu.

Bei Klassen gibt es nur **Einfachvererbung**, dh jede Klasse hat genau eine direkte Superklasse. Wird keine angegeben, ist das implizit `java.lang.Object`. Eine Klasse kann aber beliebig viele **Interfaces** implementieren (`implements`). So ist Mehrfachvererbung von Typen möglich.

Möglichkeiten zur Verwendung (Beispiele in diesem Package):

| Variante | Beispiel |
|---|---|
| **Einfache Vererbung** | [`Car`](Car.java) extends [`Vehicle`](Vehicle.java) |
| **Mehrstufige Vererbung** | [`ElectricCar`](ElectricCar.java) extends `Car` extends `Vehicle` extends `Object` |
| **Hierarchische Vererbung** | `Car` und [`Bicycle`](Bicycle.java) erben beide von `Vehicle` |
| **Abstrakte Klassen** | `Vehicle` gibt gemeinsamen Code vor und erzwingt mit einer abstrakten Methode, dass jede Subklasse sie implementiert |
| **Interfaces** | [`Chargeable`](Chargeable.java) wird von Klassen aus verschiedenen Hierarchien implementiert (`ElectricCar` und [`Smartphone`](Smartphone.java)) |

Wozu? Code-Wiederverwendung, Spezialisierung ("is-a"-Beziehung) und vor allem **Polymorphismus**. Ein Objekt einer Subklasse kann überall verwendet werden, wo die Superklasse erwartet wird. Zur Laufzeit wird trotzdem die überschriebene Methode der Subklasse ausgeführt.

Ausführen: [`Main`](Main.java)
