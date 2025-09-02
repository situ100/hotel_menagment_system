import javax.swing.*;
import java.io.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

public class HmsSwingApp {
    private static final File DATA_FILE =
            new File(System.getProperty("user.dir"), "hms_data.ser");

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            } catch (Exception ignored) {}

            try {
                zaladuj();
            } catch (Exception ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(null,
                        "Problem przy wczytywaniu danych:\n" + ex.getMessage(),
                        "Błąd", JOptionPane.ERROR_MESSAGE);
            }
            MainFrame frame = new MainFrame();
            frame.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
            frame.setSize(1000, 620);
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
            frame.addWindowListener(new java.awt.event.WindowAdapter() {
                @Override public void windowClosing(java.awt.event.WindowEvent e) {
                    try { zapisz(); } catch (Exception ex) { ex.printStackTrace(); }
                }
            });
            System.out.println("SER path: " + DATA_FILE.getAbsolutePath());
        });
    }
    private static void zaladuj() throws IOException, ClassNotFoundException {
        if (DATA_FILE.exists()) {
            wczytaj();
        } else {
            dane();
            zapisz();
        }
    }
    static void zapisz() throws IOException {
        File parent = DATA_FILE.getParentFile();
        if (parent != null && !parent.exists()) parent.mkdirs();
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(DATA_FILE))) {
            ObjectPlus.writeExtents(oos);
        }
    }
    private static void wczytaj() throws IOException, ClassNotFoundException {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(DATA_FILE))) {
            ObjectPlus.readExtents(ois);
        }
    }
    private static void dane() {
        //TYPY
        TypPokoju standard = new TypPokoju("Standard", BigDecimal.valueOf(200));
        TypPokoju deluxe   = new TypPokoju("Deluxe",   BigDecimal.valueOf(350));

        //POKOJE
        Pokoj p101 = new Pokoj("101", 1, standard);
        Pokoj p102 = new Pokoj("102", 1, standard);
        Pokoj p201 = new Pokoj("201", 2, deluxe);
        Pokoj p202 = new Pokoj("202", 2, deluxe);
        Pokoj p301 = new Pokoj("301", 3, deluxe);

        //GOSCIE
        Gosc g1 = new Gosc("Karol", "Nowak", "karol@example.com");
        Gosc g2 = new Gosc("Anna", "Zielińska", "anna@example.com");
        Gosc g3 = new Gosc("Marek", "Bak", "marek@example.com");
        Gosc g4 = new Gosc("Joanna", "Lis", "joanna@example.com");
        Gosc g5 = new Gosc("Tomasz", "Lewandowski", "tomek@example.com");
        Gosc gHistoria = new Gosc("Ewa", "Nowak", "ewa@example.com");

        //FIRMA
        Firma f = new Firma("ACME Sp. z o.o.", "1234567890", "ul. Testowa 1", 0.1);
        g1.setFirma(f);

        //REZERWACJE
        Rezerwacja r1 = new Rezerwacja(LocalDate.now(), LocalDate.now().plusDays(2)); r1.addLink(Rezerwacja.ROLE_GOSC, Gosc.ROLE_REZERWACJE, g1);
        Rezerwacja r2 = new Rezerwacja(LocalDate.now(), LocalDate.now().plusDays(1)); r2.addLink(Rezerwacja.ROLE_GOSC, Gosc.ROLE_REZERWACJE, g2);
        Rezerwacja r3 = new Rezerwacja(LocalDate.now(), LocalDate.now().plusDays(3)); r3.addLink(Rezerwacja.ROLE_GOSC, Gosc.ROLE_REZERWACJE, g3);
        Rezerwacja r4 = new Rezerwacja(LocalDate.now(), LocalDate.now().plusDays(2)); r4.addLink(Rezerwacja.ROLE_GOSC, Gosc.ROLE_REZERWACJE, g4);
        Rezerwacja r5 = new Rezerwacja(LocalDate.now(), LocalDate.now().plusDays(1)); r5.addLink(Rezerwacja.ROLE_GOSC, Gosc.ROLE_REZERWACJE, g5);

        //KAROL KIEDYS
        Rezerwacja r1Hist = new Rezerwacja(LocalDate.now().minusDays(20), LocalDate.now().minusDays(18));
        r1Hist.addLink(Rezerwacja.ROLE_GOSC, Gosc.ROLE_REZERWACJE, g1);
        Zameldowanie z1Hist = new Zameldowanie(LocalDateTime.now().minusDays(19), 2);
        z1Hist.addLink(Zameldowanie.ROLE_GOSC, Gosc.ROLE_ZAMELDOWANIA, g1);
        z1Hist.addLink(Zameldowanie.ROLE_POKOJ, Pokoj.ROLE_ZAMELDOWANIA, p201);
        z1Hist.addLink(Zameldowanie.ROLE_REZERWACJA, Rezerwacja.ROLE_ZAMELDOWANIA, r1Hist);
        p201.setStan(StanPokoju.ZAJETY);
        new Wymeldowanie(LocalDateTime.now().minusDays(18), z1Hist);

        //ANNA KIEDYS
        Rezerwacja r2HistA = new Rezerwacja(LocalDate.now().minusDays(12), LocalDate.now().minusDays(11));
        r2HistA.addLink(Rezerwacja.ROLE_GOSC, Gosc.ROLE_REZERWACJE, g2);
        Zameldowanie z2HistA = new Zameldowanie(LocalDateTime.now().minusDays(12).withHour(15), 1);
        z2HistA.addLink(Zameldowanie.ROLE_GOSC, Gosc.ROLE_ZAMELDOWANIA, g2);
        z2HistA.addLink(Zameldowanie.ROLE_POKOJ, Pokoj.ROLE_ZAMELDOWANIA, p202);
        z2HistA.addLink(Zameldowanie.ROLE_REZERWACJA, Rezerwacja.ROLE_ZAMELDOWANIA, r2HistA);
        p202.setStan(StanPokoju.ZAJETY);
        new Wymeldowanie(LocalDateTime.now().minusDays(11).withHour(10), z2HistA);
        p202.setStan(StanPokoju.WOLNY);
        r2HistA.setStatus(StatusRezerwacji.ZREALIZOWANA);

        Rezerwacja r2HistB = new Rezerwacja(LocalDate.now().minusDays(30), LocalDate.now().minusDays(28));
        r2HistB.addLink(Rezerwacja.ROLE_GOSC, Gosc.ROLE_REZERWACJE, g2);
        Zameldowanie z2HistB = new Zameldowanie(LocalDateTime.now().minusDays(29), 2);
        z2HistB.addLink(Zameldowanie.ROLE_GOSC, Gosc.ROLE_ZAMELDOWANIA, g2);
        z2HistB.addLink(Zameldowanie.ROLE_POKOJ, Pokoj.ROLE_ZAMELDOWANIA, p201);
        z2HistB.addLink(Zameldowanie.ROLE_REZERWACJA, Rezerwacja.ROLE_ZAMELDOWANIA, r2HistB);
        new Wymeldowanie(LocalDateTime.now().minusDays(28), z2HistB);
        p201.setStan(StanPokoju.WOLNY);
        r2HistB.setStatus(StatusRezerwacji.ZREALIZOWANA);

        //MAREK KIEDYS
        Rezerwacja r3Hist = new Rezerwacja(LocalDate.now().minusDays(9), LocalDate.now().minusDays(7));
        r3Hist.addLink(Rezerwacja.ROLE_GOSC, Gosc.ROLE_REZERWACJE, g3);
        Zameldowanie z3Hist = new Zameldowanie(LocalDateTime.now().minusDays(8), 2);
        z3Hist.addLink(Zameldowanie.ROLE_GOSC, Gosc.ROLE_ZAMELDOWANIA, g3);
        z3Hist.addLink(Zameldowanie.ROLE_POKOJ, Pokoj.ROLE_ZAMELDOWANIA, p202);
        z3Hist.addLink(Zameldowanie.ROLE_REZERWACJA, Rezerwacja.ROLE_ZAMELDOWANIA, r3Hist);
        new Wymeldowanie(LocalDateTime.now().minusDays(7), z3Hist);
        p202.setStan(StanPokoju.WOLNY);
        r3Hist.setStatus(StatusRezerwacji.ZREALIZOWANA);

        //JOANA KIEDYS
        Rezerwacja r4Hist = new Rezerwacja(LocalDate.now().minusDays(16), LocalDate.now().minusDays(14));
        r4Hist.addLink(Rezerwacja.ROLE_GOSC, Gosc.ROLE_REZERWACJE, g4);
        Zameldowanie z4Hist = new Zameldowanie(LocalDateTime.now().minusDays(15), 1);
        z4Hist.addLink(Zameldowanie.ROLE_GOSC, Gosc.ROLE_ZAMELDOWANIA, g4);
        z4Hist.addLink(Zameldowanie.ROLE_POKOJ, Pokoj.ROLE_ZAMELDOWANIA, p201);
        z4Hist.addLink(Zameldowanie.ROLE_REZERWACJA, Rezerwacja.ROLE_ZAMELDOWANIA, r4Hist);
        new Wymeldowanie(LocalDateTime.now().minusDays(14), z4Hist);
        p201.setStan(StanPokoju.WOLNY);
        r4Hist.setStatus(StatusRezerwacji.ZREALIZOWANA);

        //TOMASZ KIEDYS
        Rezerwacja r5Hist = new Rezerwacja(LocalDate.now().minusDays(40), LocalDate.now().minusDays(38));
        r5Hist.addLink(Rezerwacja.ROLE_GOSC, Gosc.ROLE_REZERWACJE, g5);
        Zameldowanie z5Hist = new Zameldowanie(LocalDateTime.now().minusDays(39), 2);
        z5Hist.addLink(Zameldowanie.ROLE_GOSC, Gosc.ROLE_ZAMELDOWANIA, g5);
        z5Hist.addLink(Zameldowanie.ROLE_POKOJ, Pokoj.ROLE_ZAMELDOWANIA, p202);
        z5Hist.addLink(Zameldowanie.ROLE_REZERWACJA, Rezerwacja.ROLE_ZAMELDOWANIA, r5Hist);
        new Wymeldowanie(LocalDateTime.now().minusDays(38), z5Hist);
        p202.setStan(StanPokoju.WOLNY);
        r5Hist.setStatus(StatusRezerwacji.ZREALIZOWANA);

        //RECEPCJONISCI
        new Recepcjonista("Julia", "Kowalska", "recepcja@hotel.pl");
        new Recepcjonista("Piotr", "Mazur", null);
    }
}
