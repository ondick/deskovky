public class Deskovka {
    private String nazev;
    private int cena;
    public Deskovka(String nazev, int cena) {
        this.nazev = nazev;
        this.cena = cena;
    }

    public String getNazev() {
        return nazev;
    }

    public int getCena() {
        return cena;
    }

    public void setNazev(String nazev) {
        this.nazev = nazev;
    }

    public void setCena(int cena) {
        this.cena = cena;
    }

    @Override
    public String toString() {
        return "Nazev deskovky: " + nazev + ", Cena: " + cena + "Kč.";
    }
}
