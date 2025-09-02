import java.io.Serializable;
import java.util.Objects;

public class Pokoj extends ObjectPlusPlus implements Serializable {

    public static final String ROLE_LOKATOR = "lokator";
    public static final String ROLE_ZAMELDOWANIA = "zameldowania";

    private String id;
    private String numer;
    private int pietro;
    private StanPokoju stan = StanPokoju.WOLNY;
    private TypPokoju typ;

    public Pokoj() {}

    public Pokoj(String numer, int pietro, TypPokoju typ) {
        this.id = java.util.UUID.randomUUID().toString();
        this.numer = Objects.requireNonNull(numer);
        this.pietro = pietro;
        this.typ = Objects.requireNonNull(typ);
    }
    public void dokonajRezerwacji(Rezerwacja r) {
        if (r == null) return;
        addLink(Gosc.ROLE_REZERWACJE, "pokoje", r);
        if (this.stan == StanPokoju.WOLNY) {
            this.stan = StanPokoju.ZAREZERWOWANY;
        }
    }
    public void zamelduj(Gosc gosc) {
        if (gosc == null) throw new IllegalArgumentException("Gość jest wymagany");
        gosc.addLink(Gosc.ROLE_ZAMIESZKUJE, ROLE_LOKATOR, this, null, 1);
        this.stan = StanPokoju.ZAJETY;
    }
    public void wymelduj() {
        for (ObjectPlusPlus g : getLinks(ROLE_LOKATOR)) {
            removeLink(ROLE_LOKATOR, Gosc.ROLE_ZAMIESZKUJE, g);
        }
        this.stan = StanPokoju.DO_SPRZATANIA;
    }

    public void zglosAwarię(String opis) {
        this.stan = StanPokoju.AWARIA;
    }

    public void zakonczNaprawe() {
        if (getLinks(ROLE_LOKATOR).isEmpty()) {
            this.stan = StanPokoju.WOLNY;
        } else {
            this.stan = StanPokoju.ZAJETY;
        }
    }

    public void zakonczSprzatanie() {
        if (getLinks(ROLE_LOKATOR).isEmpty()) {
            this.stan = StanPokoju.WOLNY;
        } else {
            this.stan = StanPokoju.ZAJETY;
        }
    }

    public void zmienStatus(StanPokoju nowyStatus) {
        this.stan = Objects.requireNonNull(nowyStatus);
    }

    public String getId() { return id; }
    public String getNumer() { return numer; }
    public int getPietro() { return pietro; }
    public StanPokoju getStan() { return stan; }
    public void setStan(StanPokoju stan) { this.stan = Objects.requireNonNull(stan); }
    public TypPokoju getTyp() { return typ; }

    @Override
    public String toString() {
        return "Pokój " + numer + " [" + (typ!=null?typ.getStandard():"?") + "], " + stan;
    }
}
