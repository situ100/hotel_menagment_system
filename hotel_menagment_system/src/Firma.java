import java.io.Serializable;
import java.util.*;

public class Firma extends ObjectPlusPlus implements Serializable {
    public static final String ROLE_PRACOWNICY = "pracownicy";
    public static final String ROLE_FIRMA = "firma";

    private String id;
    private String nazwa;
    private String nip;
    private String adres;
    private Double rabat;

    public Firma() {}

    public Firma(String nazwa, String nip, String adres, Double rabat) {
        this.id = java.util.UUID.randomUUID().toString();
        this.nazwa = Objects.requireNonNull(nazwa);
        this.nip = nip;
        this.adres = adres;
        this.rabat = rabat;
    }

    public String getId() { return id; }
    public String getNazwa() { return nazwa; }

    @Override
    public String toString() { return nazwa; }
}
