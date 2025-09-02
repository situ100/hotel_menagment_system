import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;

public class Zameldowanie extends ObjectPlusPlus implements Serializable {
    public static final String ROLE_GOSC = "gosc";
    public static final String ROLE_POKOJ = "pokoj";
    public static final String ROLE_REZERWACJA = "rezerwacja";

    private String id;
    private LocalDateTime dataCzas;
    private int liczbaKart;

    public Zameldowanie() {}

    public Zameldowanie(LocalDateTime dataCzas, int liczbaKart) {
        this.id = java.util.UUID.randomUUID().toString();
        this.dataCzas = dataCzas;
        this.liczbaKart = liczbaKart;
    }

    public String getId() { return id; }
    public LocalDateTime getDataCzas() { return dataCzas; }
    public int getLiczbaKart() { return liczbaKart; }

    public Gosc getGosc() {
        List<ObjectPlusPlus> l = getLinks(ROLE_GOSC);
        return l.isEmpty() ? null : (Gosc) l.get(0);
    }
    public Pokoj getPokoj() {
        List<ObjectPlusPlus> l = getLinks(ROLE_POKOJ);
        return l.isEmpty() ? null : (Pokoj) l.get(0);
    }
    public Rezerwacja getRezerwacja() {
        List<ObjectPlusPlus> l = getLinks(ROLE_REZERWACJA);
        return l.isEmpty() ? null : (Rezerwacja) l.get(0);
    }

    @Override
    public String toString() {
        return "Zameldowanie " + dataCzas + " (karty: " + liczbaKart + ", pokój: " + (getPokoj()!=null?getPokoj().getNumer():"?") + ")";
    }
}
