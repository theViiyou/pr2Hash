package de.bht.pr2.lab03.part2;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import de.bht.pr2.lab03.bookparser.Buchparser;
import de.bht.pr2.lab03.books.Buch;
import de.bht.pr2.lab03.books.Ebuch;
import de.bht.pr2.lab03.store.BookStore;

public class Tolino3BookCount {

  public static void main(String[] args) {
    /*
     * Das Ergebnis der Berechnungen sollte sein:
     * 
     * Anzahl Ebuecher bei Tolino 3: 9
     * 
     */
    List<Buch> buecherList = new ArrayList<>(Buchparser.parseDataString(BookStore.getSoldBooks()));

    Set<Buch> buecherSet = new HashSet<>(buecherList);


    filterTolinoversionEbooks(toEbuecher(buecherSet), 3);
  }

  // ----------------------------------------------------------------------------------------------------------
  // Methoden
  // ----------------------------------------------------------------------------------------------------------

  /**
   * Gibt zuerst alle Ebuch Eintraege mit der angegebene Version aus und danach
   * die Gesamtanzahl
   * 
   * @param ebooks        ein Ebuch Set
   * @param tolinoversion nach der zu filternden Version
   */
  public static void filterTolinoversionEbooks(Set<Ebuch> ebooks, int tolinoversion) {
    int counter = 0;

    if (tolinoversion > 0 && tolinoversion < 12)

      for (Ebuch e : ebooks) {
        if (e.getTolinoversion() == tolinoversion) {
          System.out.println(e);
          counter++;
        }
      }
    System.out.println();
    System.out.printf("Ebooks mit Tolinoversion %d: %d%n", tolinoversion, counter);
  }

  // ----------------------------------------------------------------------------------------------------------

  /**
   * Nimmt aus einem allgemeinen Buch-Set nur die Ebuch-Instanzen und erstellt
   * ein Ebuch-HashSet
   * 
   * @param buecherSet ein Set mit Buch-Objekten
   * @return ein Set mit Ebuch
   */
  public static Set<Ebuch> toEbuecher(Set<Buch> buecherSet) {
    Set<Ebuch> ebooks = new HashSet<>();

    if (buecherSet == null || buecherSet.isEmpty()) {
      System.out.println("Das Set ist leer oder null.");
      return ebooks;
    }

    for (Buch buch : buecherSet) {

      if (buch instanceof Ebuch) {
        Ebuch ebuch = (Ebuch) buch;
        ebooks.add(ebuch);
      }

    }

    return ebooks;
  }

}
