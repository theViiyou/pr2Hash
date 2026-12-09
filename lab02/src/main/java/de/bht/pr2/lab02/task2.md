Git
Der Code für diese Aufgabe ist im Ordner "lab02" zu finden.

Teil 1: Student-Konstruktor testen
In der letzten Hausaufgaben haben Sie den Konstruktor in der Student-Klasse geschrieben. Jetzt möchten wir den Konstruktor testen.


Zu diesem Teil kannst du entweder Ihren eigenen Code oder die Musterlösung benutzen. Der Code zur Musterlösung findest du in git (lab02).
Finden deine Student-Klasse. Der Konstruktor wirft diverse Exceptions in verschiedenen Situationen
Lass den Konstruktor so und ändere es nicht.
Hinweis: Um die Ausnahmebehandlung einfacher zu machen, kannst gerne deine eigenen Ausnahmen ungeprüft, d.h. ableitend von RuntimeException machen.
Erstelle eine neue Klasse als JUnit-Test-Case.
Mit einer Methode und einer @Test Annotation schreibst du eine Test-Methode. 
Schreibe nun JUnit-Test-Cases, in dem du den Konstruktor gegen die Daten für gültige Studierenden-Daten  testest. Du kannst dafür gerne die Daten aus der Main von Übung1 verwenden.

Schreibe anschließend auch Tests für ungültige Fälle. Dabei solltest du darauf achten, dass du Tests für jede mögliche Exception einen Test schreibst.

Teil 2: Implementierungen verschiedener Sort-Algorithmen testen
Nehmen wir einmal an, dass Sie als Hausaufgabe im Algorithmen-Kurs 3 verschiedene Sort-Algorithmen implementiert haben. Jetzt möchten wir die Korrektheit der Implementierungen prüfen.

Die Implementierungen der Sort-Algorithmen sind schon in git (lab02) vorhanden. 
(Es gibt keinen Bug in den Implementierungen. Lassen Sie die Klassen so und ändern Sie sie nicht.)
Schreiben Sie einen JUnit-Test-Case, in dem alle 3 Implementierungen gegen dasselbe int-Array geprüft werden.
Erstellen Sie ein int-Array mit gemischten Zahlen (es bring ja nichts, wenn das array vorsortiert ist).
Mit einer der drei Implementierung das Array sortieren.
Das sortierte Array gegen das erwartete Ergebnis prüfen.
Fragen Sie sich selbst, ob es in Ihrem Fall sinnvoll ist, @BeforeAll, @BeforeEach, @AfterEach oder @AfterAll zu benutzen? Und wenn ja, genau welche davon sollte benutzt werden? Was wäre die effizienteste Benutzung?