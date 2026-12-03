package de.bht.pr2.lab03.books;

import java.util.Objects;

public class Buch {

    private String titel;
    private double preis;
    private int auflage;

    public Buch(String titel, double preis, int auflage) {

        this.titel = titel;
        this.preis = preis;
        this.auflage = auflage;

    }

    public String getTitel() {
        return this.titel;
    }

    public double getPreis() {
        return this.preis;
    }

    public int getAuflage() {
        return this.auflage;
    }

    private void setPreis(double p) {
        this.preis = p;
    }

    private void setAuflage(int a) {
        this.auflage = a;
    }

    public boolean equals(Object object) {
        boolean boo = false;

        if (this == object) {
            boo = true;
        }

        else if (object == null) {
            boo = false;
        }

        else if (object instanceof Buch) {
            Buch buch = (Buch) object;

            if (titel.equals(buch.getTitel()) && auflage == (buch.getAuflage())) {
                boo = true;
            }
        }

        return boo;
    }

    public int hashCode() {
        int hash = Objects.hash(titel, auflage);
        return hash;
    }

    public String toString() {
        return "\n--------------------------------------------------------------------------------------" + "\n" +
                "Typ: " + this.getClass().getSimpleName() + "\nTitel: " + this.titel + "\nPreis: " + this.preis
                + "\nAuflage: "
                + this.auflage;
    }
}