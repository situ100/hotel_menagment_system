import javax.swing.*;
import javax.swing.event.ListSelectionEvent;
import java.awt.*;
import java.time.LocalDate;
import java.util.stream.Collectors;

public class MainFrame extends JFrame {

    private final DefaultListModel<Gosc> goscieModel = new DefaultListModel<>();
    private final DefaultListModel<Zameldowanie> zameldowaniaModel = new DefaultListModel<>();
    private final JList<Gosc> listaGosci = new JList<>(goscieModel);
    private final JList<Zameldowanie> listaZameldowan = new JList<>(zameldowaniaModel);

    public MainFrame() {
        super("HMS – UC2 Zameldowanie (Swing)");
        buildUi();
        zaladujGoscDzisiaj();
    }

    private void buildUi() {
        JToolBar tb = new JToolBar();
        JButton btnZamelduj = new JButton("Zamelduj");
        tb.add(btnZamelduj);

        JSplitPane split = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT);
        split.setResizeWeight(0.45);

        JPanel left = new JPanel(new BorderLayout(8,8));
        left.add(new JLabel("Goście do zameldowania DZISIAJ (status: NOWA)"), BorderLayout.NORTH);
        listaGosci.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        left.add(new JScrollPane(listaGosci), BorderLayout.CENTER);

        JPanel right = new JPanel(new BorderLayout(8,8));
        right.add(new JLabel("Historia zameldowań"), BorderLayout.NORTH);
        right.add(new JScrollPane(listaZameldowan), BorderLayout.CENTER);

        split.setLeftComponent(left);
        split.setRightComponent(right);

        setLayout(new BorderLayout());
        add(tb, BorderLayout.NORTH);
        add(split, BorderLayout.CENTER);

        listaGosci.addListSelectionListener(this::wybierzGoscia);
        btnZamelduj.addActionListener(e -> onZamelduj());
    }

    private void zaladujGoscDzisiaj() {
        goscieModel.clear();
        for (Gosc g : Util.all(Gosc.class)) {
            boolean kandydat = g.getRezerwacje().stream().anyMatch(r ->
                    r.getStatus() == StatusRezerwacji.NOWA &&
                            !LocalDate.now().isBefore(r.getOd()) &&
                            !LocalDate.now().isAfter(r.getDoDnia()));
            if (kandydat) goscieModel.addElement(g);
        }
        if (!goscieModel.isEmpty()) {
            if (listaGosci.getSelectedIndex() < 0) listaGosci.setSelectedIndex(0);
            wczytajHistorieGoscia();
        } else {
            zameldowaniaModel.clear();
        }
    }

    private void wybierzGoscia(ListSelectionEvent e) {
        if (!e.getValueIsAdjusting()) {
            wczytajHistorieGoscia();
        }
    }

    private void wczytajHistorieGoscia() {
        zameldowaniaModel.clear();
        Gosc g = listaGosci.getSelectedValue();
        if (g != null) {
            for (Zameldowanie z : g.getZameldowania()) {
                zameldowaniaModel.addElement(z);
            }
        }
    }

    private void onZamelduj() {
        Gosc g = listaGosci.getSelectedValue();
        if (g == null) {
            JOptionPane.showMessageDialog(this, "Wybierz gościa z listy.", "Uwaga", JOptionPane.WARNING_MESSAGE);
            return;
        }
        java.util.List<Pokoj> wolne = Util.all(Pokoj.class).stream()
                .filter(p -> p.getStan()==StanPokoju.WOLNY || p.getStan()==StanPokoju.ZAREZERWOWANY)
                .collect(Collectors.toList());
        if (wolne.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Brak wolnych pokoi.", "Uwaga", JOptionPane.WARNING_MESSAGE);
            return;
        }
        Pokoj pokoj = (Pokoj) JOptionPane.showInputDialog(this, "Wybierz pokój:",
                "Zameldowanie", JOptionPane.PLAIN_MESSAGE, null, wolne.toArray(), wolne.get(0));
        if (pokoj == null) return;

        String sKarty = JOptionPane.showInputDialog(this, "Liczba kart (1-4):", "2");
        int karty = 1;
        try { karty = Math.max(1, Math.min(4, Integer.parseInt(sKarty))); } catch (Exception ignored) {}

        Rezerwacja rez = g.getRezerwacje().stream()
                .filter(r -> r.getStatus()==StatusRezerwacji.NOWA &&
                        !LocalDate.now().isBefore(r.getOd()) &&
                        !LocalDate.now().isAfter(r.getDoDnia()))
                .findFirst().orElse(null);

        Recepcjonista rcp = Util.all(Recepcjonista.class).stream().findFirst()
                .orElse(new Recepcjonista("Jan", "Recepcjonista", null));

        try {
            rcp.utworzZameldowanie(g, rez, pokoj, karty);
            goscieModel.removeElement(g);
            HmsSwingApp.zapisz();
            wczytajHistorieGoscia();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Błąd zameldowania: " + ex.getMessage(), "Błąd", JOptionPane.ERROR_MESSAGE);
        }
    }
}
