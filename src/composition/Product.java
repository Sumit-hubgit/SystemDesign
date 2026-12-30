package composition;

public class Product {
    private final String productId;
    private final String name;
    private final long price;

    public Product(String productId, String name, long price) {
        this.productId = productId;
        this.name = name;
        this.price = price;
    }

    public String getProductId() {
        return productId;
    }

    public long getPrice() {
        return price;
    }
}
