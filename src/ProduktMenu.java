import java.util.Objects;

public class ProduktMenu {
    private String kod;
    private String nazwa;
    private double cena;
    private String kategoria;
    private static int liczbaProduktow = 0;

    public ProduktMenu(String kod, String nazwa, String kategoria, double cena) {
        this.kod = kod;
        this.nazwa = nazwa;
        this.kategoria = kategoria;
        this.cena = cena;
        this.liczbaProduktow++;
    }

    public String getKod() {
        return kod;
    }

    public String getNazwa() {
        return nazwa;
    }

    public double getCena() {
        return cena;
    }

    public String getKategoria() {
        return kategoria;
    }

    public static int getLiczbaProduktow() {
        return liczbaProduktow;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        ProduktMenu that = (ProduktMenu) o;
        return Objects.equals(kod, that.kod);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(kod);
    }

    @Override
    public String toString() {
        return "Produkt: " + nazwa + " | Kod: " + kod + " | Cena: " + cena + " zł";
    }

}
