import java.util.ArrayList;

public class Zamowienie {
    private int numerZamowienia;
    private KlientKawiarni klient;
    private ArrayList<ProduktMenu> produkty;
    private boolean oplacone;
    private static int kolejnyNumer;

    public Zamowienie(KlientKawiarni klient) {
        this.klient = klient;
        this.produkty = new ArrayList<>();
        this.oplacone = false;
        this.numerZamowienia = ++kolejnyNumer;
    }
    public void dodajProdukt(ProduktMenu produkt) {
        this.produkty.add(produkt);
    }
    public double policzWartosc() {
        double suma = 0;
        for (ProduktMenu produkt : produkty) {
            suma += produkt.getCena();
        }
        return suma;
    }
    public int policzLiczbeProduktow() {
        return this.produkty.size();
    }
    public void oznaczJakoOplacone() {
        this.oplacone = true;
    }
    public static int pobierzkolejnyNumer() {
        return  kolejnyNumer;
    }
    @Override
    public String toString() {
        return "Zamówienie nr: " + numerZamowienia +
                "\nKlient: " + klient +
                "\nLiczba produktów: " + produkty.size() +
                "\nDo zapłaty: " + policzWartosc() + " zł" +
                "\nStatus: " + (oplacone ? "Opłacone" : "Do opłacenia");
    }

}
