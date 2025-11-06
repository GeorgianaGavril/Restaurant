package restaurant.gavril.georgiana.main;

import restaurant.gavril.georgiana.model.Product;
import restaurant.gavril.georgiana.ui.RestaurantUI;
import restaurant.gavril.georgiana.utils.Utils;

import javax.swing.*;
import java.util.List;

/**
 * Clasa principală a aplicației Restaurant.
 * Se ocupă cu inițializarea interfeței și a datelor din fișier.
 */
public class Main {
    /**
     * Metoda principală care pornește aplicația.
     *
     * @param args argumente primite la rularea programului
     */
    public static void main(String[] args) {

        try {
            UIManager.setLookAndFeel(new com.formdev.flatlaf.FlatIntelliJLaf());
            UIManager.put("Button.arc", 20);
            UIManager.put("Component.arc", 20);
            UIManager.put("Button.focusWidth", 0);
            UIManager.put("Button.shadowWidth", 1);
        } catch (Exception e) {
            e.printStackTrace();
        }

        // Citește produsele din fișier și creează un JFrame pentru parte de UI
        List<Product> menu = Utils.readProductsFromTxt("src/restaurant/gavril/georgiana/produse.txt");
        SwingUtilities.invokeLater(() -> new RestaurantUI(menu).setVisible(true));
    }
}