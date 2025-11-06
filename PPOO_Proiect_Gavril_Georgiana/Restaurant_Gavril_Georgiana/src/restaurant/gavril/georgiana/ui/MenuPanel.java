package restaurant.gavril.georgiana.ui;

import restaurant.gavril.georgiana.model.Product;

import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.util.List;

/**
 * Clasa {@code MenuPanel} reprezintă interfața grafică în care sunt afișate produsele din meniu.
 * <p>
 * Fiecare produs este afișat sub forma unui card care conține o imagine, denumirea produsului,
 * prețul și un buton „Add” care permite adăugarea produsului în lista de cumpărături (cart).
 * Panoul este derulabil și conține, de asemenea, un buton „Back” pentru revenirea la ecranul anterior.
 * </p>
 */

public class MenuPanel extends JPanel {
    MenuPanel() {}

    /**
     * Creează un nou panou de meniu care afișează produsele disponibile.
     *
     * @param menu      lista de produse disponibile în meniu
     * @param onBack    acțiunea care se execută la apăsarea butonului „Back”
     * @param products  lista de produse adăugate în coșul de cumpărături
     */
    public MenuPanel(List<Product> menu, Runnable onBack, List<Product> products) {
        setLayout(new BorderLayout());

        JPanel grid = new JPanel(new GridLayout(0, 3, 20, 20));
        grid.setBorder(BorderFactory.createEmptyBorder(20, 40, 20, 40));
        grid.setBackground(new Color(250, 245, 240));

        for (Product p : menu) {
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

            JButton addButton = new JButton("Add");
            addButton.setFont(new Font("SansSerif", Font.BOLD, 12));
            addButton.setForeground(new Color(70, 50, 30));
            addButton.setBackground(new Color(255, 225, 175));
            card.putClientProperty("JComponent.outline", new Color(103, 74, 52));
            addButton.addActionListener(e -> products.add(p));

            JPanel bottomPanel = new JPanel(new GridLayout(2, 1));
            bottomPanel.setBackground(Color.WHITE);
            bottomPanel.add(priceLabel);
            bottomPanel.add(addButton);

            card.add(imageLabel, BorderLayout.NORTH);
            card.add(nameLabel, BorderLayout.CENTER);
            card.add(bottomPanel, BorderLayout.SOUTH);

            grid.add(card);
        }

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
        bottomPanel.add(backButton);

        add(scrollPane, BorderLayout.CENTER);
        add(bottomPanel, BorderLayout.SOUTH);
    }

    /**
     * Redimensionează o imagine la dimensiunile specificate, păstrând o calitate bună a afișării.
     *
     * @param srcImg imaginea originală
     * @param w      lățimea dorită
     * @param h      înălțimea dorită
     * @return       imaginea redimensionată
     */
    private Image getScaledImage(Image srcImg, int w, int h) {
        BufferedImage resizedImg = new BufferedImage(w, h, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g2 = resizedImg.createGraphics();
        g2.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BILINEAR);
        g2.drawImage(srcImg, 0, 0, w, h, null);
        g2.dispose();
        return resizedImg;
    }
}
