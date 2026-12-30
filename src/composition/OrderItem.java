package composition;

public class OrderItem {
    private final String productId;
    private final int quantity;
    private final long unitPrice;

    // No public constructor: only Order creates its items
    OrderItem(String productId, int quantity, long unitPrice) {
        this.productId = productId;
        this.quantity = quantity;
        this.unitPrice = unitPrice;
    }

    public String getProductId() {
        return productId;
    }

    public long getLineTotal() {
        return quantity * unitPrice;
    }
}
