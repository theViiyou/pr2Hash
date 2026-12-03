package de.bht.pr2.lab03.books;

import java.util.Objects;

public class Hoerbuch extends Buch {

    private String abspielmodus;

    public Hoerbuch(String titel, double preis, int auflage, String abspielmodus) {
        super(titel, preis, auflage);
        this.abspielmodus = abspielmodus;
    }

    public String getAbspielmodus() {
        return abspielmodus;
    }

    public void setAbspielmodus(String abspielmodus) {
        this.abspielmodus = abspielmodus;
    }

    @Override
    public String toString() {
        return super.toString() + "\nAbspielmodus: " + this.abspielmodus;
    }

    // @Override
    // public int hashCode() {
    //     int hash = super.hashCode() + Objects.hash(abspielmodus);
    //     return hash;
    // }

}
