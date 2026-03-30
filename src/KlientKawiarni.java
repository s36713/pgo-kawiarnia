import java.util.Objects;

public class KlientKawiarni {
    private int idKlienta;
    private String imie;
    private String nazwisko;
    private String email;

    public KlientKawiarni(int idKlienta, String imie, String nazwisko, String email) {
        this.idKlienta = idKlienta;
        this.imie = imie;
        this.nazwisko = nazwisko;
        this.email = email;
    }
    public int getIdKlienta() {
        return idKlienta;
    }
    public String getImie() {
        return imie;
    }
    public String getNazwisko() {
        return nazwisko;
    }
    public String getEmail() {
        return email;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        KlientKawiarni that = (KlientKawiarni) o;
        return idKlienta == that.idKlienta && Objects.equals(email, that.email);
    }

    @Override
    public int hashCode() {
        return Objects.hash(idKlienta, email);
    }

    @Override
    public String toString() {
        return  "IdKlienta: " + idKlienta  + " | imie : " + imie + " | nazwisko: " + nazwisko + " | email: " + email;
    }
}
