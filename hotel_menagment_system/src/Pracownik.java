import java.io.Serializable;

public class Pracownik extends Osoba implements Serializable {
    private String stanowisko;

    public Pracownik() {}
    public Pracownik(String imie, String nazwisko, String kontakt, String stanowisko) {
        super(imie, nazwisko, kontakt);
        this.stanowisko = stanowisko;
    }

    public String getStanowisko() { return stanowisko; }

    @Override
    public String toString() {
        return super.toString() + " (" + stanowisko + ")";
    }
}
