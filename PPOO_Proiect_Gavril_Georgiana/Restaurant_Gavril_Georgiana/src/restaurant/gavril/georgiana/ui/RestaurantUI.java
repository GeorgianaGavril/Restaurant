package restaurant.gavril.georgiana.ui;

import restaurant.gavril.georgiana.utils.ProductType;
import restaurant.gavril.georgiana.model.Order;
import restaurant.gavril.georgiana.model.Product;
import restaurant.gavril.georgiana.utils.Utils;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Clasa {@code RestaurantUI} reprezintă interfața principală a aplicației restaurantului.
 * <p>
 * Această clasă extinde JFrame și gestionează întregul flux de navigare dintre panouri,
 * folosind un CardLayout. Interfața oferă utilizatorului posibilitatea de a:
 * <ul>
 *     <li>vizualiza categoriile principale de produse (mic dejun, fel principal, băuturi și deserturi);</li>
 *     <li>adăuga produse în coș;</li>
 *     <li>vizualiza și gestiona conținutul coșului de cumpărături;</li>
 *     <li>finaliza o comandă și genera un raport.</li>
 * </ul>
 * </p>
 */
public class RestaurantUI extends JFrame {
    private CardLayout cardLayout;
    private JPanel mainPanel;
    private List<Product> menu;
    private List<Product> products;
    private List<Order> orders;

    /**
     * Creează fereastra principală a aplicației restaurantului.
     *
     * @param menu lista completă de produse disponibile în restaurant
     */
    public RestaurantUI(List<Product> menu) {
        ImageIcon icon = new ImageIcon("src/images/vintage.png");
        setIconImage(icon.getImage());

        this.menu = menu;
        products = new ArrayList<>();
        orders = Utils.readOrdersFromTxt("src/restaurant/gavril/georgiana/orders.txt");
        setTitle("Restaurant");
        setSize(1000, 600);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // Crearea și configurarea antetului (titlu și butonul de coș)
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(new Color(255, 239, 213));
        header.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));

        JLabel title = new JLabel("Restaurant Menu 🍽️", SwingConstants.CENTER);
        title.setFont(new Font("SansSerif", Font.BOLD, 26));
        title.setForeground(new Color(70, 50, 30));

        JButton cart = new JButton("🛒 Cart");
        cart.setFont(new Font("SansSerif", Font.PLAIN, 16));
        cart.setBackground(new Color(255, 248, 220));
        cart.setFocusPainted(false);
        cart.addActionListener(e -> openCart());

        header.add(title, BorderLayout.CENTER);
        header.add(cart, BorderLayout.EAST);
        add(header, BorderLayout.NORTH);

        // Panoul principal cu layout pe carduri
        cardLayout = new CardLayout();
        mainPanel = new JPanel(cardLayout);

        // Panou cu categoriile de produse
        JPanel categoryPanel = new JPanel(new GridLayout(1, 3, 30, 30));
        categoryPanel.setBorder(BorderFactory.createEmptyBorder(50, 50, 50, 50));
        categoryPanel.setBackground(new Color(245, 245, 245));

        JButton breakfastBtn = makeCategoryButton("Breakfast", ProductType.BREAKFAST, "src/images/breakfast.png");
        JButton mainBtn = makeCategoryButton("Main Course", ProductType.MAIN_COURSE, "src/images/main.png");
        JButton dessertBtn = makeCategoryButton("Drinks & Dessert", ProductType.DRINKS_DESSERT, "src/images/drinks.png");

        categoryPanel.add(breakfastBtn);
        categoryPanel.add(mainBtn);
        categoryPanel.add(dessertBtn);

        mainPanel.add(categoryPanel, "categories");
        add(mainPanel);

        JLabel infoLabel = new JLabel("Select products from the menu");
        infoLabel.setFont(new Font("SansSerif", Font.BOLD, 12));
        infoLabel.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0));
        infoLabel.setForeground(Color.GRAY);
        infoLabel.setHorizontalAlignment(SwingConstants.CENTER);
        add(infoLabel, BorderLayout.SOUTH);
    }

    /**
     * Creează un buton de categorie pentru una dintre secțiunile meniului.
     *
     * @param title    textul afișat pe buton
     * @param type     tipul de produse corespunzător categoriei
     * @param iconPath calea către imaginea folosită pentru buton
     * @return un buton configurat pentru categoria respectivă
     */
    private JButton makeCategoryButton(String title, ProductType type, String iconPath) {
        ImageIcon icon = new ImageIcon(iconPath);
        Image img = icon.getImage().getScaledInstance(70, 50, Image.SCALE_SMOOTH);
        JButton btn = new JButton(title, new ImageIcon(img));
        btn.setFont(new Font("SansSerif", Font.BOLD, 18));
        btn.setHorizontalTextPosition(SwingConstants.CENTER);
        btn.setVerticalTextPosition(SwingConstants.BOTTOM);
        btn.setPreferredSize(new Dimension(200, 200));
        btn.setBackground(new Color(255, 250, 240));
        btn.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(210, 180, 140), 2),
                BorderFactory.createEmptyBorder(10, 10, 10, 10)
        ));
        btn.setFocusPainted(false);
        btn.addActionListener(e -> openCategory(type));
        return btn;
    }


    /**
     * Deschide pagina corespunzătoare unei anumite categorii de produse (mic dejun, fel principal etc.).
     *
     * @param type tipul produselor care trebuie afișate
     */
    private void openCategory(ProductType type) {
        List<Product> filtered = menu.stream()
                .filter(p -> p.getType() == type)
                .toList();

        JPanel panel = PanelFactory.createPanel(
                "menu",
                filtered,
                products,
                orders,
                mainPanel,
                cardLayout,
                () -> cardLayout.show(mainPanel, "categories")
        );

        mainPanel.add(panel, type.name());
        cardLayout.show(mainPanel, type.name());
    }

    /**
     * Deschide pagina coșului de cumpărături, unde utilizatorul poate vizualiza,
     * elimina produse sau finaliza o comandă.
     */
    private void openCart() {
        JPanel panel = PanelFactory.createPanel(
                "cart",
                menu,
                products,
                orders,
                mainPanel,
                cardLayout,
                () -> cardLayout.show(mainPanel, "categories")
        );

        mainPanel.add(panel, "cart");
        cardLayout.show(mainPanel, "cart");
    }
}
