package de.bht.pr2.lab03.books;

import java.util.Objects;

public class Ebuch extends Buch {

    private int tolinoversion;

    public Ebuch(String titel, double preis, int auflage, int tolinoversion) {
        super(titel, preis, auflage);
        this.tolinoversion = tolinoversion;
    }

    public int getTolinoversion() {
        return this.tolinoversion;
    }

    public void setTolinoversion(int tolinoversion) {
        this.tolinoversion = tolinoversion;
    }

    @Override
    public String toString() {
        return super.toString() + "\nTolinoversion: " + this.tolinoversion;
    }

    // @Override
    // public int hashCode() {
    //     int hash = super.hashCode() + Objects.hash(tolinoversion);
    //     return hash;
    // }

}
