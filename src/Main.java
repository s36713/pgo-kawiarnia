public class Main {
    public static void main(String[] args){
        ProduktMenu espresso = new ProduktMenu("123", "Espresso", "kawa", 11.0);
        ProduktMenu sernik = new ProduktMenu("124", "Sernik", "Deser", 15.0);
        ProduktMenu herbata = new ProduktMenu("125", "Herbata", "Napoje", 9.5);

        KlientKawiarni klient = new KlientKawiarni(100 , "Jan", "Kowalski", "jkowalski@gmail.com");

         Zamowienie zamowienie = new Zamowienie(klient);
         zamowienie.dodajProdukt(espresso);
         zamowienie.dodajProdukt(sernik);
         zamowienie.dodajProdukt(herbata);

         System.out.println(klient);
         System.out.println(zamowienie);
         System.out.println("Łączna wartość: " + zamowienie.policzWartosc());
         System.out.println("Liczba pozycji: " + zamowienie.policzLiczbeProduktow());
         System.out.println("Liczba produktow utworzonych w systemie: " + ProduktMenu.getLiczbaProduktow());
        ProduktMenu kopiaEspresso = new ProduktMenu("123", "Espresso Dubel", "kawa", 11.0);
        System.out.println("Czy produkty są równe? " + espresso.equals(kopiaEspresso));
        zamowienie.oznaczJakoOplacone();
        System.out.println(zamowienie);
    }
}