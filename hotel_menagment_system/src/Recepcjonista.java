import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Recepcjonista extends Pracownik {

    public Recepcjonista() {}
    public Recepcjonista(String imie, String nazwisko, String kontakt) {
        super(imie, nazwisko, kontakt, "Recepcjonista");
    }

    public List<Rezerwacja> wyszukajRezerwacje(Gosc gosc) {
        if (gosc == null) return List.of();
        return new ArrayList<>(gosc.getRezerwacje());
    }

    public Zameldowanie utworzZameldowanie(Gosc gosc, Rezerwacja rezerwacja, Pokoj pokoj, int liczbaKart) {
        if (gosc == null || pokoj == null) throw new IllegalArgumentException("Brak gościa lub pokoju");
        if (pokoj.getStan() != StanPokoju.WOLNY && pokoj.getStan() != StanPokoju.ZAREZERWOWANY) {
            throw new IllegalStateException("Pokój nie jest dostępny");
        }
        var z = new Zameldowanie(LocalDateTime.now(), liczbaKart);
        z.addLink(Zameldowanie.ROLE_GOSC, Gosc.ROLE_ZAMELDOWANIA, gosc);
        z.addLink(Zameldowanie.ROLE_POKOJ, Pokoj.ROLE_ZAMELDOWANIA, pokoj);
        if (rezerwacja != null) {
            z.addLink(Zameldowanie.ROLE_REZERWACJA, Rezerwacja.ROLE_ZAMELDOWANIA, rezerwacja);
            rezerwacja.setStatus(StatusRezerwacji.ZAMELDOWANA);
        }
        gosc.addLink(Gosc.ROLE_ZAMIESZKUJE, Pokoj.ROLE_LOKATOR, pokoj, null, 1);
        pokoj.setStan(StanPokoju.ZAJETY);
        return z;
    }

    public void wymelduj(Zameldowanie z) {
        if (z == null) return;
        Pokoj pokoj = z.getPokoj();
        if (pokoj != null) {
            pokoj.setStan(StanPokoju.DO_SPRZATANIA);
        }
    }
}
