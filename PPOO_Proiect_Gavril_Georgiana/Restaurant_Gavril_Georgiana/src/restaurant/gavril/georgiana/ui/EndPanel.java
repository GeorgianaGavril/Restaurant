package restaurant.gavril.georgiana.ui;

import restaurant.gavril.georgiana.model.Order;
import restaurant.gavril.georgiana.model.Product;
import restaurant.gavril.georgiana.utils.Utils;

import javax.swing.*;
import java.awt.*;
import java.util.List;

/**
 * Clasa {@code EndPanel} reprezintă ecranul final afișat după plasarea unei comenzi.
 * <p>
 * Această interfață mulțumește utilizatorului pentru comandă și oferă două opțiuni:
 * revenirea la meniul principal și generarea unui raport cu comenzile efectuate.
 * </p>
 */
public class EndPanel extends JPanel {
    EndPanel() {}

    /**
     * Creează un nou panou final care apare după trimiterea unei comenzi.
     *
     * @param onBack     acțiunea executată la apăsarea butonului „Back to Menu”
     * @param orderList  lista comenzilor efectuate până în prezent
     * @param menu       lista completă de produse din meniu, utilizată pentru generarea raportului
     */
    public EndPanel(Runnable onBack, List<Order> orderList, List<Product> menu) {
        setLayout(new BorderLayout());
        setBackground(new Color(255, 249, 244));
        setBorder(BorderFactory.createEmptyBorder(40, 0, 20, 0));

        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBorder(BorderFactory.createEmptyBorder(40, 40, 40, 40));
        panel.setBackground(new Color(255, 249, 244));

        JLabel thanksLabel = new JLabel("Thank you for your order!");
        thanksLabel.setFont(new Font("SansSerif", Font.BOLD, 20));
        thanksLabel.setForeground(new Color(70, 50, 30));
        thanksLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        panel.add(thanksLabel);

        panel.add(Box.createRigidArea(new Dimension(0, 25)));

        JButton backBtn = new JButton("Back to Menu");
        backBtn.setFont(new Font("SansSerif", Font.BOLD, 14));
        backBtn.setBackground(new Color(255, 230, 200));
        backBtn.setAlignmentX(Component.CENTER_ALIGNMENT);
        backBtn.addActionListener(e -> onBack.run());
        panel.add(backBtn);

        panel.add(Box.createRigidArea(new Dimension(0, 10)));

        JButton reportBtn = new JButton("Generate Report");
        reportBtn.setFont(new Font("SansSerif", Font.BOLD, 14));
        reportBtn.setBackground(new Color(203, 181, 157));
        reportBtn.setAlignmentX(Component.CENTER_ALIGNMENT);
        // Generează raportul comenzilor într-un fișier text
        reportBtn.addActionListener(e ->
                Utils.writeReportInTxt("src/restaurant/gavril/georgiana/report.txt", orderList, menu)
        );
        panel.add(reportBtn);

        add(panel, BorderLayout.CENTER);
    }
}
