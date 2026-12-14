# Question 2

> Wie kann man vermeiden, dass ein Member (Instanzvariable, Methode) einer Klasse in einer Subklasse geerbt / verwendet wird? Sind Konstruktoren und Initializer ebenfalls erbbar?

Ob ein Member vererbt wird, hängt vom **Access Modifier** ab:

| Modifier | Subklasse im selben Package | Subklasse in anderem Package |
|---|---|---|
| `private` | nicht vererbt | nicht vererbt |
| *(keiner)* package-private | vererbt | nicht vererbt |
| `protected` | vererbt | vererbt |
| `public` | vererbt | vererbt |

- **`private`**: Das Member wird nicht vererbt. Die Subklasse kann es weder verwenden noch überschreiben. Das Feld existiert aber trotzdem im Objekt der Subklasse. Zugreifen kann sie nur indirekt über geerbte `public`/`protected` Methoden (siehe `checkPassword()` in [`Person`](Person.java)).
- **package-private**: [`Student`](Student.java) (selbes Package) kann `nickname` verwenden, [`Employee`](other/Employee.java) (anderes Package) nicht.
- **`final` Methode**: Die Methode wird vererbt und kann aufgerufen werden, darf aber **nicht überschrieben** werden (`getName()` in `Person`).
- **`final` Klasse**: Von der Klasse kann gar nicht geerbt werden ([`Admin`](Admin.java)).

**Konstruktoren** werden **nicht vererbt**. Jede Klasse braucht ihre eigenen Konstruktoren und ruft mit `super(...)` einen Konstruktor der Superklasse auf. Fehlt dieser Aufruf, fügt der Compiler automatisch `super()` ein. Hat die Superklasse keinen parameterlosen Konstruktor, muss `super(...)` explizit aufgerufen werden. Obwohl [`Parent`](Parent.java) einen Konstruktor `Parent()` hat, funktioniert `new Child()` nicht, weil [`Child`](Child.java) nur `Child(String)` deklariert.

**Initializer** (`static { }` und `{ }`) werden ebenfalls **nicht vererbt**, da sie keine Members sind. Beim Erzeugen eines Subklassen-Objekts werden die Initializer der Superklasse aber automatisch mit ausgeführt. Die Reihenfolge ist:

1. Static Initializer der Superklasse, dann der Subklasse (nur einmal, beim Laden der Klasse)
2. Instance Initializer der Superklasse, dann Konstruktor der Superklasse
3. Instance Initializer der Subklasse, dann Konstruktor der Subklasse

Ausführen: [`Main`](Main.java)
