# Question 7

> Was ist der Unterschied zwischen Vererbung (Inheritance) und Datenkapselung (Encapsulation)?

Die beiden Konzepte lösen unterschiedliche Probleme und betreffen unterschiedliche Beziehungen.

| | Datenkapselung (Encapsulation) | Vererbung (Inheritance) |
|---|---|---|
| Idee | Interne Daten verstecken, Zugriff nur über definierte Methoden | Eine Klasse übernimmt Members einer anderen Klasse und erweitert sie |
| Beziehung | zwischen einem **Objekt und der Außenwelt** | zwischen **zwei Klassen** ("is-a") |
| Umsetzung | `private` Felder, `public` Getter/Methoden mit Prüfungen | `extends` (und `implements`) |
| Ziel | Gültiger Zustand (Invarianten), interne Änderungen ohne Auswirkung auf Aufrufer | Code-Wiederverwendung, Spezialisierung, Polymorphismus |

**Datenkapselung**: In [`BankAccount`](BankAccount.java) ist `balance` `private`. Ändern kann man den Kontostand nur über `deposit()` und `withdraw()`, die ungültige Beträge ablehnen. So kann der Kontostand nie negativ werden. Ohne Kapselung ([`OpenAccount`](OpenAccount.java)) kann jeder `balance = -1000` setzen.

**Vererbung**: [`SavingsAccount`](SavingsAccount.java) erbt von `BankAccount`, verwendet `deposit()`, `withdraw()` und `getBalance()` weiter und ergänzt `addInterest()`. Ein `SavingsAccount` kann überall verwendet werden, wo ein `BankAccount` erwartet wird.

**Zusammenspiel**: Die beiden Konzepte schließen sich nicht aus, sondern werden gemeinsam verwendet. Kapselung gilt auch gegenüber Subklassen. `SavingsAccount` kann `balance` nicht direkt ändern und muss `deposit()` verwenden. Dadurch gelten die Prüfungen der Superklasse automatisch auch für die Subklasse. Würde `balance` `protected` sein, könnte jede Subklasse die Regeln umgehen. Vererbung kann die Kapselung also schwächen, wenn die Superklasse zu viel von ihrer Implementierung preisgibt.

Ausführen: [`Main`](Main.java)
