import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Objects;

public class Platnosc extends ObjectPlusPlus implements Serializable {
    private String id;
    private BigDecimal kwota;
    private LocalDateTime dataCzas;
    private MetodaPlatnosci metoda;

    public Platnosc() {}

    public Platnosc(BigDecimal kwota, LocalDateTime dataCzas, MetodaPlatnosci metoda) {
        this.id = java.util.UUID.randomUUID().toString();
        this.kwota = Objects.requireNonNull(kwota);
        this.dataCzas = Objects.requireNonNull(dataCzas);
        this.metoda = Objects.requireNonNull(metoda);
    }

    public BigDecimal getKwota() { return kwota; }
}
