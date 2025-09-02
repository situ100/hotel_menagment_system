import java.io.Serializable;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

public class TypPokoju extends ObjectPlusPlus implements Serializable {
    private String id;
    private String standard;
    private BigDecimal cenaBazowa;
    private final List<String> wyposazenie = new ArrayList<>();

    public TypPokoju() {}

    public TypPokoju(String standard, BigDecimal cenaBazowa) {
        this.id = java.util.UUID.randomUUID().toString();
        this.standard = Objects.requireNonNull(standard);
        this.cenaBazowa = Objects.requireNonNull(cenaBazowa);
    }

    public String getId() { return id; }
    public String getStandard() { return standard; }
    public java.math.BigDecimal getCenaBazowa() { return cenaBazowa; }
    public List<String> getWyposazenie() { return Collections.unmodifiableList(wyposazenie); }
    public void dodajWyposazenie(String e) { if (e!=null && !e.isBlank()) wyposazenie.add(e); }

    @Override
    public String toString() {
        return standard + " (" + cenaBazowa + " PLN)";
    }
}
