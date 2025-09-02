import java.io.Serializable;

public class ZadanieSprzatania extends ObjectPlusPlus implements Serializable {
    public static final String ROLE_ZLECONE_PRZEZ = "zleconePrzez";
    public static final String ROLE_WYKONANE_PRZEZ = "wykonanePrzez";

    private String id;
    private String priorytet;
    private String status;
    private Pokoj pokoj;

    public ZadanieSprzatania() {}

    public ZadanieSprzatania(String priorytet, String status, Pokoj pokoj) {
        this.id = java.util.UUID.randomUUID().toString();
        this.priorytet = priorytet;
        this.status = status;
        this.pokoj = pokoj;
    }
}
