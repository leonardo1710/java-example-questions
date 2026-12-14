# Question 13

> Kann ein Interface innerhalb eines anderen Interface deklariert werden? Welchen Vorteil bietet es, falls es möglich ist?

**Ja.** Ein Interface kann ein anderes Interface (oder auch eine Klasse, ein Enum oder einen Record) enthalten. Ein solches **Nested Interface** ist innerhalb eines Interfaces implizit `public` und `static`. Von außen spricht man es mit `Äußeres.Inneres` an.

In [`TemperatureSensor`](TemperatureSensor.java) ist `Listener` als Nested Interface deklariert. [`Display`](Display.java) implementiert `TemperatureSensor.Listener`. Innerhalb von [`RoomSensor`](RoomSensor.java), das `TemperatureSensor` implementiert, reicht `Listener`.

Vorteile:

- **Logische Gruppierung**: Was nur im Zusammenhang mit dem äußeren Interface Sinn ergibt, steht auch dort. Man sieht sofort, dass ein `Listener` zu einem `TemperatureSensor` gehört.
- **Namespace**: Der Name `Listener` ist sehr allgemein. Durch die Verschachtelung gibt es keine Namenskonflikte mit anderen `Listener`-Interfaces.
- **Weniger Dateien und bessere Lesbarkeit**: Zusammengehörige Typen stehen an einer Stelle.

Ein bekanntes Beispiel aus dem JDK ist **`Map.Entry`**, ein Eintrag (Key-Value-Paar) in einer `Map`.

# Question 14

> Können private and protected Variablen in einem Interface deklariert werden? Kann eine Methode in einem Interface final oder static deklariert werden?

**Variablen**: `private` und `protected` sind **nicht erlaubt**. Jede Variable in einem Interface ist implizit **`public static final`**, also eine Konstante. Sie muss deshalb sofort initialisiert werden und kann nicht mehr geändert werden. Instanzvariablen gibt es in Interfaces nicht.

**Methoden**:

| Modifier | Erlaubt? | Erklärung |
|---|---|---|
| *(keiner)* | ja | implizit `public abstract` |
| `default` | ja (seit Java 8) | Methode mit Implementierung, wird vererbt (siehe Question 23) |
| `static` | **ja** (seit Java 8) | Muss eine Implementierung haben. Wird nur über den Interface-Namen aufgerufen (`TemperatureSensor.toFahrenheit()`) und **nicht** an implementierende Klassen vererbt. |
| `private` | ja (seit Java 9) | Hilfsmethode für `default` und `static` Methoden, von außen unsichtbar |
| `final` | **nein** | Widerspricht dem Zweck eines Interfaces. Abstrakte Methoden müssen überschrieben werden, und `default` Methoden sollen überschreibbar sein. |
| `protected` | nein | Interfaces kennen nur `public` und `private` |

Alle verbotenen Varianten stehen als Kommentar mit Compile-Fehler in [`TemperatureSensor`](TemperatureSensor.java).

Ausführen: [`Main`](Main.java)
