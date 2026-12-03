package de.bht.pr2.lab03.part4;

import static de.bht.pr2.lab03.part2.Tolino3BookCount.toEbuecher;
import static de.bht.pr2.lab03.part3.StreamingAudioBookCount.toHoerbuecher;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import de.bht.pr2.lab03.bookparser.Buchparser;
import de.bht.pr2.lab03.books.Buch;
import de.bht.pr2.lab03.store.BookStore;

public class GroupByBookType {

	public static void main(String[] args) {
		/*
		 * Das Ergebnis der Berechnungen sollte sein:
		 * 
		 * Buecher Anzahl: 6
		 * Buch: 7 Minuten am Tag (2016)
		 * Buch: Der Heimweg (2016)
		 * Buch: Ohne Schuld (2020)
		 * Buch: Escape Room (2020)
		 * Buch: Der Heimweg (2020)
		 * Buch: Ohne Schuld (2016)
		 * Ebuecher Anzahl: 4
		 * Ebuch: Ohne Schuld (2020)
		 * Ebuch: Der Heimweg (2020)
		 * Ebuch: Zwei Handvoll Leben (2020)
		 * Ebuch: Kingsbridge - Der Morgen einer neuen Zeit (2020)
		 * Hoerbuecher Anzahl: 5
		 * Hoerbuch: QualityLand 2.0 (2019)
		 * Hoerbuch: Funken Mord (2018)
		 * Hoerbuch: QualityLand 2.0 (2018)
		 * Hoerbuch: Funken Mord (2019)
		 * Hoerbuch: Harry Potter - alle 7 Baende (2018)
		 * 
		 */

		List<Buch> buecherList = new ArrayList<>(Buchparser.parseDataString(BookStore.getSoldBooks()));

		Set<Buch> buecherSet = new HashSet<>(buecherList);

		// printUniqueBooksByType(buecherSet, "Buecher Anzahl: ", "Buch: ");

		printUniqueBooksByType(toEbuecher(buecherSet), "Buecher Anzahl: ", "Ebuch: ");
		System.out.println();
		printUniqueBooksByType(toHoerbuecher(buecherSet), "Buecher Anzahl: ", "Hoerbuch: ");

	}

	private static void printUniqueBooksByType(Set<? extends Buch> buecherSet, String label, String prefix) {
		System.out.println(label + buecherSet.size());
		for (Buch buch : buecherSet) {
			System.out.println(prefix + buch.getTitel() + " (" + buch.getAuflage() + ")");
		}
	}

}
