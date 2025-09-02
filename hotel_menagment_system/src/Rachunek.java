import java.io.Serializable;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Rachunek extends ObjectPlusPlus implements Serializable {
    public static final String ROLE_PLATNOSCI = "platnosci";
    public static final String ROLE_RACHUNEK = "rachunek";

    private String id;
    private String status = "OTWARTY";
    private final List<Platnosc> platnosci = new ArrayList<>();

    public Rachunek() {
        this.id = java.util.UUID.randomUUID().toString();
    }

    public void dodajPlatnosc(Platnosc p) throws Exception {
        if (p == null) return;
        addPart(ROLE_PLATNOSCI, ROLE_RACHUNEK, p);
        platnosci.add(p);
    }

    public BigDecimal suma() {
        return platnosci.stream()
                .map(Platnosc::getKwota)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    public List<Platnosc> getPlatnosci() { return Collections.unmodifiableList(platnosci); }
}
