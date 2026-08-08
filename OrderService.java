public class OrderService {

    private final InventoryService inventoryService;
    private final PricingService pricingService;

    public OrderService(InventoryService inventoryService, PricingService pricingService) {
        this.inventoryService = inventoryService;
        this.pricingService = pricingService;
    }

    public Order placeOrder(String productId, int quantity) {
        if (!inventoryService.isAvailable(productId, quantity)) {
            throw new IllegalStateException("Product not available: " + productId);
        }
        double total = pricingService.calculateTotal(productId, quantity);
        inventoryService.reduceStock(productId, quantity);
        return new Order(productId, quantity, total);
    }
}
