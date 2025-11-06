package restaurant.gavril.georgiana.model;

import restaurant.gavril.georgiana.utils.ProductType;

/**
 * Clasa de produse ce conține specificațiile fiecărui produs.
 */
public class Product implements Cloneable {
    private int id;
    private String name;
    private float price;
    private Enum<ProductType> type;
    private String imagePath;

    public Product(int id, String name, float price, Enum<ProductType> type, String imagePath) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.type = type;
        this.imagePath = imagePath;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public float getPrice() {
        return price;
    }

    public void setPrice(float price) {
        this.price = price;
    }

    public Enum<ProductType> getType() {
        return type;
    }

    public void setType(Enum<ProductType> type) {
        this.type = type;
    }

    public String getImagePath() {
        return imagePath;
    }

    public void setImagePath(String imagePath) {
        this.imagePath = imagePath;
    }

    @Override
    public String toString() {
        final StringBuilder sb = new StringBuilder("Product{");
        sb.append("id=").append(id);
        sb.append(", name='").append(name).append('\'');
        sb.append(", price=").append(price);
        sb.append(", type=").append(type);
        sb.append(", imagePath=").append(type);
        sb.append('}');
        return sb.toString();
    }

    @Override
    public Product clone() {
        try {
            Product clone = (Product) super.clone();
            clone.id = id;
            clone.name = name;
            clone.price = price;
            clone.type = type;
            clone.imagePath = imagePath;
            return clone;
        } catch (CloneNotSupportedException e) {
            throw new AssertionError();
        }
    }
}
