package restaurant.gavril.georgiana.ui;

import restaurant.gavril.georgiana.model.Order;
import restaurant.gavril.georgiana.model.Product;
import restaurant.gavril.georgiana.utils.Utils;

import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * Panou grafic care afișează produsele adăugate în coșul utilizatorului.
 * Permite vizualizarea produselor, eliminarea lor și plasarea unei comenzi.
 *
 * <p>Acest panou conține o grilă de carduri pentru fiecare produs, un buton de comandă
 * și un buton de revenire la ecranul anterior. De asemenea, la plasarea unei comenzi
 * se salvează datele în fișierul de comenzi și se trece automat la ecranul final
 * de confirmare a comenzii.</p>
 *
 * @author Gavril Georgiana
 * @version 1.0
 */

public class CartPanel extends JPanel {
    CartPanel() {}

    /**
     * Creează un panou de tip „Cart” (coș de cumpărături).
     *
     * @param products  lista produselor aflate în coș
     * @param onBack    acțiunea care se execută la apăsarea butonului „Back”
     * @param orders    lista tuturor comenzilor existente
     * @param mainPanel panoul principal al aplicației, folosit pentru navigare
     * @param cardLayout layout-ul principal care controlează afișarea paginilor
     * @param menu      lista completă de produse din meniu
     */
    public CartPanel(List<Product> products, Runnable onBack, List<Order> orders, JPanel mainPanel, CardLayout cardLayout, List<Product> menu) {
        setLayout(new BorderLayout());

        JPanel grid = new JPanel(new GridLayout(0, 2, 20, 20));
        grid.setBorder(BorderFactory.createEmptyBorder(20, 40, 20, 40));
        grid.setBackground(new Color(250, 245, 240));

        // Afișează fiecare produs din coș
        for (Product p : products) {
            JPanel card = new JPanel(new BorderLayout());
            card.putClientProperty("JComponent.outline", new Color(103, 74, 52));
            card.setBackground(Color.WHITE);
            card.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

            ImageIcon icon = new ImageIcon(p.getImagePath());
            Image img = getScaledImage(icon.getImage(), 120, 90);
            JLabel imageLabel = new JLabel(new ImageIcon(img));
            imageLabel.setHorizontalAlignment(SwingConstants.CENTER);

            JLabel nameLabel = new JLabel(p.getName(), SwingConstants.CENTER);
            nameLabel.setFont(new Font("SansSerif", Font.BOLD, 14));
            nameLabel.setForeground(new Color(70, 50, 30));

            JLabel priceLabel = new JLabel(p.getPrice() + " RON", SwingConstants.CENTER);
            priceLabel.setFont(new Font("SansSerif", Font.PLAIN, 13));
            priceLabel.setForeground(new Color(110, 80, 50));

            JButton deleteButton = new JButton("Remove");
            deleteButton.setFont(new Font("SansSerif", Font.BOLD, 12));
            deleteButton.setForeground(new Color(70, 50, 30));
            deleteButton.setBackground(new Color(255, 225, 175));
            card.putClientProperty("JComponent.outline", new Color(103, 74, 52));
            deleteButton.addActionListener(e -> {
                products.remove(p);
                // Actualizează vizual coșul după ștergerea produsului
                grid.remove(card);
                grid.revalidate();
                grid.repaint();
            });

            JPanel bottomPanel = new JPanel(new GridLayout(2, 1));
            bottomPanel.setBackground(Color.WHITE);
            bottomPanel.add(priceLabel);
            bottomPanel.add(deleteButton);

            card.add(imageLabel, BorderLayout.NORTH);
            card.add(nameLabel, BorderLayout.CENTER);
            card.add(bottomPanel, BorderLayout.SOUTH);

            grid.add(card);
        }

        JButton orderButton = new JButton("Order");
        orderButton.setFont(new Font("SansSerif", Font.BOLD, 14));
        orderButton.setBackground(new Color(203, 181, 157));
        orderButton.setFocusPainted(false);
        orderButton.addActionListener(e -> placeAnOrder(orders, products, mainPanel, cardLayout, menu));

        JButton backButton = new JButton("Back");
        backButton.setFont(new Font("SansSerif", Font.BOLD, 14));
        backButton.setBackground(new Color(255, 230, 200));
        backButton.setFocusPainted(false);
        backButton.addActionListener(e -> onBack.run());

        JScrollPane scrollPane = new JScrollPane(grid);
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);
        scrollPane.getVerticalScrollBar().setUnitIncrement(16);
        scrollPane.setBorder(BorderFactory.createEmptyBorder());
        scrollPane.getViewport().setBackground(new Color(250, 245, 240));

        JPanel bottomPanel = new JPanel();
        bottomPanel.setBackground(new Color(250, 245, 240));
        bottomPanel.setBorder(BorderFactory.createMatteBorder(1, 0, 0, 0, new Color(200, 190, 180)));
        bottomPanel.add(orderButton);
        bottomPanel.add(backButton);

        add(scrollPane, BorderLayout.CENTER);
        add(bottomPanel, BorderLayout.SOUTH);
    }

/**
 * Metodă care finalizează comanda curentă și o adaugă în lista de comenzi.
 * După salvarea datelor, utilizatorul este redirecționat către panoul final (EndPanel).
 *
 * @param orders lista comenzilor totale
 * @param products produsele din comanda curentă
 * @param mainPanel panoul principal (containerul aplicației)
 * @param cardLayout sistemul de layout pentru navigarea între panouri
 * @param menu lista completă a produselor din meniu
 */
    private void placeAnOrder(List<Order> orders, List<Product> products, JPanel mainPanel, CardLayout cardLayout, List<Product> menu) {
        List<Product> newProductList = new ArrayList<>();
        for (Product p : products) {
            newProductList.add(p.clone());
        }
        orders.add(new Order(newProductList, LocalDateTime.now()));
        Utils.writeOrdersInTxt("src/restaurant/gavril/georgiana/orders.txt", orders);

        JPanel panel = PanelFactory.createPanel(
                "end",
                menu,
                products,
                orders,
                mainPanel,
                cardLayout,
                () -> cardLayout.show(mainPanel, "categories")
        );
        mainPanel.add(panel, "end");
        cardLayout.show(mainPanel, "end");
    }

    private Image getScaledImage(Image srcImg, int w, int h) {
        BufferedImage resizedImg = new BufferedImage(w, h, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g2 = resizedImg.createGraphics();
        g2.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BILINEAR);
        g2.drawImage(srcImg, 0, 0, w, h, null);
        g2.dispose();
        return resizedImg;
    }
}
