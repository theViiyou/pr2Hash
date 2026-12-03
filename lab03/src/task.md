Die Geschichte

Du bist der Daten-Analyst im Buchhändler Thalia!

Thalia verkauft nicht nur traditionelle Bücher, sondern auch Ebücher und Hörbücher. Du erhältst die Daten zu bestellten und verkauften Büchern. Deine Aufgabe ist es, aus den Daten verschiedene Information zu berechnen.

Aufgaben
Der Zweck dieser Übung ist, dass du ein Programm selber gestaltest und implementierst, um ein Problem zu lösen. Konkret heißt das, du musst selber entscheiden, welche Package(s), Klasse(n), Attribut(e), Methode(n) usw. du brauchst. Damit du die Collections-Techniken übst, musst du die Anforderungen erfüllen, die weiter unten beschrieben sind.

Jede Aufgabe unten ergibt eine gewisse Ausgabe, die in der Console gedruckt wird. Die Übung ist in vier Aufgabenteile getrennt:

Preise summieren
Anzahl Ebücher bei Tolino 3
Anzahl Hörbücher per Streaming
Eindeutige Bücher bestimmen, nach Buch-Typ gruppieren
Vorbereitung
Die Klasse BookStore im Paket de.bht.pr2.lab03.store liefert dir die Liste der verkauften Bücher. Dabei wird eine Daten-Zeile pro Buch geliefert. Die Daten-Formate sind je nach Buch-Typ als Kommentar dargestellt.

Die Daten kannst du dir in deinem Programm folgendermaßen holen:

[...]
List<String> soldBooksData = BookStore.getSoldBooks();
[...]
Die drei Buch-Typen sollest du mittels einer Klassen-Hierarchie darstellen. Es entstehen dann z.B. 3 Klassen zu den 3 Buch-Typen.
Welcher Typ würde als eine Superklasse gut funktionieren? 
Welche Attribute gehören zu der Superklasse, welche zu den Subklassen? 
In welchem Paket sollten diese Klassen sein?

Wenn du deine Klassenhierarchie hast, dann solltest du einen Ort (Klasse) bestimmen, die den Daten-String eines Buches parst und die Buch-Objekte erzeugt.
Eignet sich eventuell sogar eine eigene Klasse dafür?
Ein eigenes Paket?

Ziel wäre, dass du eine Liste von Büchern (eine Liste für alle Sub-Typen!) erzeugst, die statt den Daten-Strings echte Java-Objekte hat. Also beispielsweise:

[...]
List<String> soldBookData = BookStore.getSoldBooks();
// ... Verarbeiten/Parsen der String-Daten und Umwandeln in Objekte ...
List<Book> soldBooks = ...
[...]

1. Preise Summieren
Summiere die Preise in den Daten. Berichte die 4 Summen in der Console: 

(1) Nur Bücher, 
(2) nur Ebücher, 
(3) nur Hörbücher 
und (4) alle 3 Buch-Typen zusammen
Hier eine möglich Ausgabe:

Summe Buch:     € 381.88
Summe Ebuch:    € 255.82
Summe Hoerbuch: € 344.58
Summe Alle:     € 982.28
Eine Main-Klasse mit einer main-Methode ist dafür vorbereitet: 
de.bht.pr2.lab03.part1.SumPrices
2. Anzahl Ebücher bei Tolino 3
Thalia verkauft auch Ebücher-Geräte eigener Marke – das Tolino. Aktuell gibt es 3 Versionen – Tolino 2, Tolino 3 und Tolino 5. In den Daten-Zeilen sind die Versionen durch ihre Versions-Ziffern dargestellt.

Zählen, wie viele Ebücher bei Tolino 3 verkauft sind. Berichten diese Anzahl in der Console.

Eine Main-Klasse mit einer main-Methode ist dafür vorbereitet: 

de.bht.pr2.lab03.part2.Tolino3BookCount
3. Anzahl Hörbücher per Streaming
Man kann ein Hörbuch auf 3 Arten hören – CD, Download und Streaming.
Zähle, wie viele Hörbücher per Streaming abgespielt werden. Berichten Sie diese Anzahl in der Console.

Eine Main-Klasse mit einer main-Methode ist dafür vorbereitet: 

de.bht.pr2.lab03.part3.StreamingAudioBookCount
4. Eindeutige Bücher bestimmen, nach Buch-Typ grup- pieren
Zwei Bücher sind gleich, wenn der Titel und die Auflage gleich sind. Z.B. sind die folgenden zwei Bücher unterschiedlich: 

     Ohne Schuld (2016)  != Ohne Schuld (2020)

Dieselbe Bedingung gilt für Ebücher und Hörbücuer.

In den Daten sieht das folgendermaßen aus:

"Ohne Schuld;Ebuch;21.99;2020;5"
[...]
"Ohne Schuld;Ebuch;21.99;2020;3"
[...]
"Ohne Schuld;Buch;24.00;2016"

Bestimme die eindeutigen (auf Englisch “unique”) Bücher (Nur Bücher! Keine Ebücher, keine Hörbucher). Drucke ihre Titel, ihre Auflagen und den Buch-Typ in der Console:
Buch: 7 Minuten am Tag (2016)
Buch: Der Heimweg (2016)
Buch: Ohne Schuld (2020)
Buch: Escape Room (2020)
Buch: Der Heimweg (2020)
Buch: Ohne Schuld (2016)
Bestimme die eindeutigen Ebücher und drucke sie ähnlich in der Console:
Ebuch: Ohne Schuld (2020)
Ebuch: Der Heimweg (2020)
Ebuch: Zwei Handvoll Leben (2020)
Ebuch: Kingsbridge - Der Morgen einer neuen Zeit (2020)
Bestimme die eindeutigen Hörbücher und drucke sie ähnlich in der Console:
Hoerbuch: QualityLand 2.0 (2019)
Hoerbuch: Funken Mord (2018)
Hoerbuch: QualityLand 2.0 (2018)
Hoerbuch: Funken Mord (2019)
Hoerbuch: Harry Potter - alle 7 Baende (2018)

Ergänze anschließend noch die Ausgabe mit der Anzahl der Bücher pro Gruppe:

Buecher Anzahl: 6
 Buch: 7 Minuten am Tag (2016)
 Buch: Der Heimweg (2016)
 Buch: Ohne Schuld (2020)
 Buch: Escape Room (2020)
 Buch: Der Heimweg (2020)
 Buch: Ohne Schuld (2016)
Ebuecher Anzahl: 4
 Ebuch: Ohne Schuld (2020)
 Ebuch: Der Heimweg (2020)
 Ebuch: Zwei Handvoll Leben (2020)
 Ebuch: Kingsbridge - Der Morgen einer neuen Zeit (2020)
Hoerbuecher Anzahl: 5
 Hoerbuch: QualityLand 2.0 (2019)
 Hoerbuch: Funken Mord (2018)
 Hoerbuch: QualityLand 2.0 (2018)
 Hoerbuch: Funken Mord (2019)
 Hoerbuch: Harry Potter - alle 7 Baende (2018)

Hinweis: 
Welche Sammlung in der Collections-Bibliothek ist besonderes geeignet, Duplizierungen zu erkennen...? 
Dafür muss man Klasse(n) ergänzen... mit welcher Meth- ode(n)...?

Eine Main-Klasse mit einer main-Methode ist dafür vorbereitet: 

de.bht.pr2.lab03.part4.GroupByBookType

Letzter Hinweis: Du hast erst kürzlich die Technik des Testens mit JUnit gelernt. Wie könntest du deine Ergebnisse in den Teilaufgaben mit Hilfe von JUnit-Tests testen? 


