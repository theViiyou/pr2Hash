package de.bht.pr2.lession04.example07;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Collection als Attribut.
 *
 * Neue Konzepte in dieser Klasse:
 * - Die Map steckt im Auto-Objekt. main() greift nie direkt auf sie zu,
 * sondern aendert sie nur ueber Methoden des Autos (Kapselung).
 * - Jedes Auto-Objekt hat seine eigene Map, weil sie im Konstruktor neu
 * erzeugt wird. Aenderungen an annasAuto betreffen kein anderes Auto.
 * - Die Ausgaben zeigen, wie sich der Zustand (Inhalt der Map) aendert:
 * - ausruestungEntfernen("Ersatzrad"): vorhandener Schluessel, Wert wird false
 * - ausruestungInstallieren("Starthilfeset"): neuer Schluessel wird angelegt
 */
public class MainProgramm7 {

  // Collection als Attribut

  public static void main(String[] args) {
    Auto annasAuto = new Auto("rot", 4, true, AutoMarke.AUDI);
    Auto gelbeAuto = new Auto("gelb", 2, true, AutoMarke.PORSCHE);
    Auto grünBMW = new Auto("grün", 4, true, AutoMarke.BMW);
    Auto orangeAuto = new Auto("orange", 2, true, AutoMarke.PORSCHE);
    Auto schwarzerVW = new Auto("schwarz", 4, true, AutoMarke.VOLKSWAGEN);
    Auto weisserMercedes = new Auto("weiß", 4, true, AutoMarke.MERCEDES_BENZ);

    // Ersatzrad=true, Warndreieck=true, Eiskratzer=false
    System.out.println(annasAuto);

    // Vorhandener Schluessel: Wert true --> false
    annasAuto.ausruestungEntfernen("Ersatzrad");

    System.out.println(annasAuto);

    // Neuer Schluessel: Paar wird hinzugefuegt
    annasAuto.ausruestungInstallieren("Starthilfeset");

    System.out.println(annasAuto);

    Map<String, Auto> autoMap = new HashMap<>();
    autoMap.put(annasAuto.getFarbe(), annasAuto);

  }
}
