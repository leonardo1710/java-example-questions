# Question 6

> Welche Regeln treffen beim Überschreiben von Methoden in Java zu?

Alle Regeln werden in [`Report`](Report.java) gezeigt, jeweils mit der erlaubten Variante als Code und der verbotenen als Kommentar inkl. Compile-Fehler. Die Superklasse ist [`Document`](Document.java).

| # | Regel | Beispiel |
|---|---|---|
| 1 | **Name und Parameterliste** müssen gleich sein. Sonst wird die Methode überladen statt überschrieben (siehe q04). | |
| 2 | Der **Return-Typ** muss gleich sein oder ein Subtyp (kovariant, siehe q05). Primitive Typen müssen exakt gleich sein. | `Number pageCount()` -> `Integer pageCount()` |
| 3 | Der **Access Modifier** darf gleich bleiben oder **weiter** werden, aber nicht enger (`private` < package-private < `protected` < `public`). | `protected format()` -> `public format()` |
| 4 | Es dürfen **keine neuen oder breiteren Checked Exceptions** geworfen werden. Weniger, speziellere oder gar keine sind erlaubt. | `save() throws IOException` -> `save() throws FileNotFoundException` |
| 5 | **Unchecked Exceptions** (`RuntimeException` und Subklassen) dürfen immer geworfen werden. | `print()` wirft `IllegalStateException` |
| 6 | **`final`** Methoden können nicht überschrieben werden. | `id()` |
| 7 | **`private`** Methoden werden nicht vererbt und daher nicht überschrieben. Eine Methode mit gleichem Namen in der Subklasse ist eine neue, unabhängige Methode. | `secret()` |
| 8 | **`static`** Methoden können nicht überschrieben, nur verdeckt werden (siehe q03 und 9). | |
| 9 | **Konstruktoren** werden nicht vererbt und können daher nicht überschrieben werden (siehe q02). | |
| 10 | Mit **`super.methode()`** kann die überschriebene Methode der Superklasse aufgerufen werden. | `format()` |
| 11 | **`@Override`** ist nicht Pflicht, sollte aber immer verwendet werden. Der Compiler prüft dann, ob wirklich überschrieben wird. | |

Die Regeln 2 bis 4 gibt es, weil ein Objekt der Subklasse überall dort funktionieren muss, wo die Superklasse erwartet wird (**Substitutionsprinzip**). Wer `Document doc` verwendet, kennt nur die Methoden von `Document`:

- Der Aufrufer erwartet eine `Number` und bekommt einen `Integer`. Das ist eine `Number`, also passt es.
- Der Aufrufer darf `format()` aufrufen. Wäre die Methode in der Subklasse enger, wäre das plötzlich verboten.
- Der Aufrufer catched nur `IOException`. Würde die Subklasse `Exception` (Superklasse) werfen, wäre sie nicht behandelt.

Bei Regel 7 sieht man den Unterschied gut in der Ausgabe: `report.revealSecret()` ist in `Document` definiert und ruft deshalb immer das private `secret()` aus `Document` auf, nicht das aus `Report`.

Ausführen: [`Main`](Main.java)
