public class Main {
    public static void main(String[] args){
        ProduktMenu espresso = new ProduktMenu("123", "Espresso", "kawa", 11.0);
        ProduktMenu sernik = new ProduktMenu("124", "Sernik", "Deser", 15.0);
        ProduktMenu herbata = new ProduktMenu("125", "Herbata", "Napoje", 9.5);

        KlientKawiarni klient = new KlientKawiarni(100 , "Jan", "Kowalski", "jkowalski@gmail.com");

    }
}