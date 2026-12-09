package de.bht.pr2.lab03.part1;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import de.bht.pr2.lab03.bookparser.Buchparser;
import de.bht.pr2.lab03.books.Buch;
import de.bht.pr2.lab03.books.Ebuch;
import de.bht.pr2.lab03.books.Hoerbuch;
import de.bht.pr2.lab03.store.BookStore;

public class SumPrices {

  public static void main(String[] args) {
    /*
     * Das Ergebnis der Berechnungen sollte sein:
     * 
     * Summe Buch: € 381.88
     * Summe Ebuch: € 255.82
     * Summe Hoerbuch: € 344.58
     * Summe Alle: € 982.28
     */
    System.out.println();

    List<Buch> buecher = new ArrayList<>(Buchparser.parseDataString(BookStore.getSoldBooks()));
    // System.out.println(buecher);

    Set<Buch> uniqueBooks = new HashSet<>(buecher);
    // System.out.println(uniqueBooks);

    printBookPrices(uniqueBooks);

  }

  // ----------------------------------------------------------------------------------------------------------
  // Methoden
  // ----------------------------------------------------------------------------------------------------------

  /**
   * Gibt jeweils für alle Buchinstanzen den Gesamtwertaus, sowie die Totalvalue
   * 
   * @param buecher ein Buch-Set
   */
  static void printBookPrices(Set<Buch> buecher) {

    double sum = 0;
    double sumB = 0;
    double sumE = 0;
    double sumH = 0;

    for (Buch b : buecher) {

      sum += b.getPreis();

      if (b instanceof Ebuch)
        sumE += b.getPreis();

      else if (b instanceof Hoerbuch)
        sumH += b.getPreis();

      else if (b instanceof Buch)
        sumB += b.getPreis();

    }

    System.out.printf("Summe alle: %.2f%n", sum);
    System.out.printf("Summe Buch: %.2f%n", sumB);
    System.out.printf("Summe Ebuch: %.2f%n", sumE);
    System.out.printf("Summe Hoerbuch: %.2f%n", sumH);

    System.out.println(buecher);
  }
}
