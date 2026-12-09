Einleitung – eine Liste von Student-Objekten erzeugen
Wir haben eine Komma-separierte Daten-Liste zu Studierenden. Dabei repräsentiert jede Zeile einen Studenten:

List<String> data = new ArrayList<>();
data.add("Anna Alt,70001,Medieninformatik,312");
data.add("Bob Berg,70002,Technische Informatik,312");
...
Wir verwenden dafür Listen aus java.util.List (Doku zum List Interface und Tutorial zur Nutzung von ArrayList).

Wir möchten jede Daten-Zeile parsen und damit:

entweder eine die Daten-Zeile vollständig in ein Student-Objekt umwandeln
oder Fehler einer fehlerhaften Daten-Zeile mit Hilfe von Exceptions berichten
Einleitung – die möglichen Ausnahmen/Fehler
Es gibt 4 mögliche Ausnahmen/Fehler beim Parsen der Daten:

Zu wenig Daten – Um ein Student-Objekt zu erzeugen braucht man 4 Daten: 
Name, 
Matrikelnummer, 
Studiengang 
und wie viel Rückmeldungsgebühr der Studierende schon bezahlt hat.

Matrikelnummer im falschen Format – Eine Matrikelnummer ist eine Ganzzahl und hat mindestens fünf Stellen.

Falscher Studiengang – Es sollen 4 gültige Studiengänge im Fachbereich VI (Medieninformatik, Technische Informatik, Druck- und Medientechnik und Screen Based Media) akzeptiert werden.

Zu wenig bezahlt – Die notwendige Rückmeldungsgebühr von 312 € wurde nicht vollständig bezahlt.

Anleitung – die konkreten Schritte 
Lade dir den Code zur Lab1 in deine IDE. Idealerweise benutzt du dafür die in deiner IDE eingebaute git-Funktionalität (z.B. IntelliJ) zum Importieren von Code. Die git-repository URL lautet: https://github.com/bht-classrooms/pr2.git . Möchtest du ohne git arbeiten, kopierst du dir die Dateien aus dem Ordner Lab1 auf deinen Rechner.

Zwei Klassen sind vorangelegt:
Student.java – Hier ist ein Konstruktor enthalten, der das Parsen übernehmen soll, und ggf. Exceptions
LabMain.java – Das Haupt-Programm, welches die Daten-Zeilen enthält und versucht Studenten-Objekte darauf zu erstellen.

Erstelle folgende Exception-Klassen:
    StudentParseException: Diese Exception wird geworfen, wenn die komma-separierte Daten-Zeile insgesamt nicht verarbeitet werden kann, wenn sie also z.B. zu wenige Kommas enthält. Als Message solltest du die ganze fehlerhafte Zeile angeben.

    RegistrationNumberException: Diese Exception wird geworfen, wenn die Matrikelnummer nicht das richtige Format hat. Als Message solltest du den falschen Wert angeben.

    WrongCourseOfStudiesException: Diese Exception wird geworfen, wenn der angegebene Studiengang nicht zu der Liste der bekannten Studiengängen aus FB VI passt. Als Message der Exception solltest du den fehlerhaften Namen angeben.

    NotPaidTuitionFeeException: Die Exception wird geworfen, wenn die Rückmeldegebühr nicht vollständig bezahlt ist. Als Message für die Exception solltest du angeben, wieviel Geld von fehlt.


Im Konstruktor der Student-Klasse schreibst du den Code, der aus der komma-separierten Daten-Zeile versucht die einzelnen Werte (Name, Matrikelnummer, ...) zu extrahieren. Sollte dabei ein Fehler auftreten, wirfst du die entsprechende Exception.

In der Schleife in LabMain solltest du einen try-catch Block innerhalb der For-Schleife einsetzen, um nicht erzeugbare Studenten zu überspringen.
Im catch-Block solltest du den Stack-Trace der fehlerhaften Verarbeitung in die Console ausgeben lassen.
Viel Spaß bei der Bearbeitung!