import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Objects;

public class Usluga extends ObjectPlusPlus implements Serializable {
    private String id;
    private String nazwa;
    private BigDecimal cena;
    private String typ;

    public Usluga() {}

    public Usluga(String nazwa, BigDecimal cena, String typ) {
        this.id = java.util.UUID.randomUUID().toString();
        this.nazwa = Objects.requireNonNull(nazwa);
        this.cena = Objects.requireNonNull(cena);
        this.typ = typ;
    }

    @Override
    public String toString() { return nazwa + " (" + cena + " PLN)"; }
}
