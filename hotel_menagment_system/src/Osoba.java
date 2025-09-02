import java.io.Serializable;
import java.util.Objects;

public abstract class Osoba extends ObjectPlusPlus implements Serializable {
    private String id;
    private String imie;
    private String nazwisko;
    private String kontakt;

    protected Osoba() {}

    public Osoba(String imie, String nazwisko, String kontakt) {
        this.id = java.util.UUID.randomUUID().toString();
        this.imie = Objects.requireNonNull(imie);
        this.nazwisko = Objects.requireNonNull(nazwisko);
        this.kontakt = kontakt;
    }

    public String getId() { return id; }
    public String getImie() { return imie; }
    public String getNazwisko() { return nazwisko; }
    public String getKontakt() { return kontakt; }

    @Override
    public String toString() {
        return imie + " " + nazwisko;
    }
}
