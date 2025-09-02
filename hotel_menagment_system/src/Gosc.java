import java.io.Serializable;
import java.util.*;

public class Gosc extends Osoba implements Serializable {

    public static final String ROLE_ZAMELDOWANIA = "zameldowania";
    public static final String ROLE_GOSC = "gosc";
    public static final String ROLE_REZERWACJE = "rezerwacje";
    public static final String ROLE_GOSC_REZ = "gosc";
    public static final String ROLE_ZAMIESZKUJE = "zamieszkuje";
    public static final String ROLE_LOKATOR = "lokator";
    public static final String ROLE_FIRMA = "firma";
    public static final String ROLE_PRACOWNICY = "pracownicy";

    private final List<String> preferencje = new ArrayList<>();

    public Gosc() {}
    public Gosc(String imie, String nazwisko, String kontakt) { super(imie, nazwisko, kontakt); }

    public void dodajPreferencje(String p) { if (p != null && !p.isBlank()) preferencje.add(p.trim()); }
    public List<String> getPreferencje() { return Collections.unmodifiableList(preferencje); }

    public java.util.List<Zameldowanie> getZameldowania() {
        java.util.List<Zameldowanie> out = new java.util.ArrayList<>();
        for (ObjectPlusPlus o : getLinks(ROLE_ZAMELDOWANIA)) out.add((Zameldowanie) o);
        return java.util.Collections.unmodifiableList(out);
    }

    public java.util.List<Rezerwacja> getRezerwacje() {
        java.util.List<Rezerwacja> out = new java.util.ArrayList<>();
        for (ObjectPlusPlus o : getLinks(ROLE_REZERWACJE)) out.add((Rezerwacja) o);
        return java.util.Collections.unmodifiableList(out);
    }

    public Pokoj getZamieszkiwanyPokoj() {
        java.util.List<ObjectPlusPlus> pokoje = getLinks(ROLE_ZAMIESZKUJE);
        if (pokoje.isEmpty()) return null;
        return (Pokoj) pokoje.get(0);
    }

    public void setFirma(Firma firma) {
        java.util.List<ObjectPlusPlus> curr = getLinks(ROLE_FIRMA);
        for (ObjectPlusPlus f : curr) removeLink(ROLE_FIRMA, ROLE_PRACOWNICY, (ObjectPlusPlus) f);
        if (firma != null) addLink(ROLE_FIRMA, ROLE_PRACOWNICY, firma, null, 1);
    }
}
