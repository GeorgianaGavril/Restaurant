package restaurant.gavril.georgiana.model;

import java.time.LocalDateTime;
import java.util.List;

/**
 * Clasa de comenzi ce conține lista de produse comandate și data și ora la care a fost efectuată comanda.
 */
public class Order {
    private List<Product> productList;
    private LocalDateTime date;

    public Order(List<Product> productList, LocalDateTime date) {
        this.productList = productList;
        this.date = date;
    }

    public List<Product> getProductList() {
        return productList;
    }

    public void setProductList(List<Product> productList) {
        this.productList = productList;
    }

    public LocalDateTime getDate() {
        return date;
    }

    public void setDate(LocalDateTime date) {
        this.date = date;
    }

    public double calculateTotal() {
        return productList.stream().mapToDouble(Product::getPrice).sum();
    }

    @Override
    public String toString() {
        final StringBuilder sb = new StringBuilder("Order{");
        sb.append("productList=").append(productList);
        sb.append(", date=").append(date);
        sb.append('}');
        return sb.toString();
    }
}
