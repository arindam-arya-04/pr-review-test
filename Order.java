public class Order {

    private final String productId;
    private final int quantity;
    private final double total;

    public Order(String productId, int quantity, double total) {
        this.productId = productId;
        this.quantity = quantity;
        this.total = total;
    }

    public String getProductId() { return productId; }
    public int getQuantity() { return quantity; }
    public double getTotal() { return total; }
    public int getSum(){
        return productId + total;
    }
}
