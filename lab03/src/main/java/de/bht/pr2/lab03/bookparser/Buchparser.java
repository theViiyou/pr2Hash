package de.bht.pr2.lab03.bookparser;

import java.util.ArrayList;
import java.util.List;

import de.bht.pr2.lab03.books.Buch;
import de.bht.pr2.lab03.books.Ebuch;
import de.bht.pr2.lab03.books.Hoerbuch;

public class Buchparser {

    public static List<Buch> parseDataString(List<String> bookdata) {
        List<Buch> bookList = new ArrayList<>();

        if (bookdata == null || bookdata.isEmpty()) {
            return bookList;
        }

        for (String row : bookdata) {
            String[] parts = row.split(";");
            String titel = parts[0];
            String typ = parts[1];
            double preis = Double.parseDouble(parts[2]);
            int auflage = Integer.parseInt(parts[3]);

            Buch buch = null;

            if (typ.equals("Buch")) {
                buch = new Buch(titel, preis, auflage);

            } else if (typ.equals("Ebuch")) {
                int tolinoversion = Integer.parseInt(parts[4]);
                buch = new Ebuch(titel, preis, auflage, tolinoversion);

            } else if (typ.equals("Hoerbuch")) {
                String abspielmodus = parts[4];
                buch = new Hoerbuch(titel, preis, auflage, abspielmodus);
            }

            if (buch != null)
                bookList.add(buch);
        }

        return bookList;
    }
}
