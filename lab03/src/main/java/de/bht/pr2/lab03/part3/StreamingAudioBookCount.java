package de.bht.pr2.lab03.part3;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import de.bht.pr2.lab03.bookparser.Buchparser;
import de.bht.pr2.lab03.books.Buch;
import de.bht.pr2.lab03.books.Hoerbuch;
import de.bht.pr2.lab03.store.BookStore;

public class StreamingAudioBookCount {

  public static void main(String[] args) {
    /*
     * Das Ergebnis der Berechnungen sollte sein:
     * 
     * Anzahl Hoerbuecher per Streaming: 5
     * 
     */

    List<Buch> buecherList = new ArrayList<>(Buchparser.parseDataString(BookStore.getSoldBooks()));

    Set<Buch> buecherSet = new HashSet<>(buecherList);

    printHoerbuecher(toHoerbuecher(buecherSet), "Streaming");
    System.out.println("\n--------------------------------------\n");
    printHoerbuecher(toHoerbuecher(buecherSet), "Netflix");

  }

  // ----------------------------------------------------------------------------------------------------------
  // Methoden
  // ----------------------------------------------------------------------------------------------------------

  public static void printHoerbuecher(Set<Hoerbuch> hoerbuecher, String abspielmodus) {
    if (!abspielmodus.equals("Streaming") && !abspielmodus.equals("CD")
        && !abspielmodus.equals("Download")) {
      System.out.println("Den Abspielmodus (" + abspielmodus + ") gibt es nicht.");
    }

    int counter = 0;

    for (Hoerbuch hoerbuch : hoerbuecher) {
      if (hoerbuch.getAbspielmodus().equals(abspielmodus)) {
        System.out.println(hoerbuch);
        counter++;
      }
    }
    System.out.println("\n--------------------------------------\n");
    System.out.println("Gesamtanzahl: " + counter);
  }

  // ----------------------------------------------------------------------------------------------------------

  /**
   * Wandelt ein allgemeines BuchSet in ein Set mit Hoerbuechern um
   * 
   * @param buecher ein Set mit jeglichen Buchinstanzen
   * @return ein Set mit nur Hoerbuechern
   */
  public static Set<Hoerbuch> toHoerbuecher(Set<Buch> buecher) {
    Set<Hoerbuch> hoerbuecher = new HashSet<>();

    if (buecher == null || buecher.isEmpty()) {
      System.out.println("Das Buchset ist null oder leer.");
      return hoerbuecher;
    }

    for (Buch buch : buecher) {
      if (buch instanceof Hoerbuch) {
        Hoerbuch hoerbuch = (Hoerbuch) buch;
        hoerbuecher.add(hoerbuch);
      }
    }

    return hoerbuecher;
  }

}
