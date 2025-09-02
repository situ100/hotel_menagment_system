import java.io.Serializable;
import java.time.LocalDateTime;

public class Wymeldowanie extends ObjectPlusPlus implements Serializable {
    public static final String ROLE_ZAMELDOWANIE = "zameldowanie";

    private String id;
    private LocalDateTime dataCzas;

    public Wymeldowanie() {}

    public Wymeldowanie(LocalDateTime dataCzas, Zameldowanie z) {
        this.id = java.util.UUID.randomUUID().toString();
        this.dataCzas = dataCzas;
        addLink(ROLE_ZAMELDOWANIE, "wymeldowanie", z);
    }
}
