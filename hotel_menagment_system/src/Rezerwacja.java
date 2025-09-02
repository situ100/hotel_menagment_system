import java.io.Serializable;
import java.time.LocalDate;
import java.util.Objects;

public class Rezerwacja extends ObjectPlusPlus implements Serializable {
    public static final String ROLE_GOSC = "gosc";
    public static final String ROLE_REZERWACJE = "rezerwacje";
    public static final String ROLE_ZAMELDOWANIA = "zameldowania";

    private String id;
    private LocalDate od;
    private LocalDate doDnia;
    private StatusRezerwacji status = StatusRezerwacji.NOWA;

    public Rezerwacja() {}

    public Rezerwacja(LocalDate od, LocalDate doDnia) {
        this.id = java.util.UUID.randomUUID().toString();
        this.od = Objects.requireNonNull(od);
        this.doDnia = Objects.requireNonNull(doDnia);
    }

    public String getId() { return id; }
    public LocalDate getOd() { return od; }
    public LocalDate getDoDnia() { return doDnia; }
    public StatusRezerwacji getStatus() { return status; }
    public void setStatus(StatusRezerwacji status) { this.status = Objects.requireNonNull(status); }

    @Override
    public String toString() {
        return "Rezerwacja " + od + " - " + doDnia + " (" + status + ")";
    }
}
