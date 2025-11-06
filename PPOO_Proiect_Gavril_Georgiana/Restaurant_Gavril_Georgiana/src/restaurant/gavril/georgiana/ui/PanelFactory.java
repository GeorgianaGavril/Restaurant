package restaurant.gavril.georgiana.ui;

import restaurant.gavril.georgiana.model.Order;
import restaurant.gavril.georgiana.model.Product;
import restaurant.gavril.georgiana.utils.UnknownCardLayoutTypeException;

import javax.swing.*;
import java.awt.*;
import java.util.List;

/**
 * Clasă ce implementeaza Simple Factory. Poate crea CartPanel, MenuPanel și EndPanel.
 */
public class PanelFactory {
    /**
     * Metodă statică care generează un Panel în funcție de parametrul type
     *
     * @param type tipul de panel
     * @param menu meniul
     * @param products produsele din Cart
     * @param orders lista de comenzi efectuate până la acel moment
     * @param mainPanel panoul principal cu layout pe carduri
     * @param cardLayout layout-ul
     * @param onBack revine la panoul principal
     * @return panelul corespunzător sau excepție definită: UnknownCardLayoutTypeException
     */
    public static JPanel createPanel(String type,
                                     List<Product> menu,
                                     List<Product> products,
                                     List<Order> orders,
                                     JPanel mainPanel,
                                     CardLayout cardLayout,
                                     Runnable onBack) {
        switch (type.toLowerCase()) {
            case "menu":
                return new MenuPanel(menu, onBack, products);
            case "cart":
                return new CartPanel(products, onBack, orders, mainPanel, cardLayout, menu);
            case "end":
                return new EndPanel(onBack, orders, menu);
            default:
                try {
                    throw new UnknownCardLayoutTypeException("Unknown panel type: " + type);
                } catch (UnknownCardLayoutTypeException e) {
                    throw new RuntimeException(e);
                }
        }
    }
}
