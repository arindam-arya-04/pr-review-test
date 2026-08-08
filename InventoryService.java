import java.util.HashMap;
import java.util.Map;

public class InventoryService {

    private final Map<String, Integer> stock = new HashMap<>();

    public boolean isAvailable(String productId, int quantity) {
        return stock.getOrDefault(productId, 0) >= quantity;
    }

    public void decrementStock(String productId, int quantity) {
        int current = stock.getOrDefault(productId, 0);
        stock.put(productId, current - quantity);
    }

    public void addStock(String productId, int quantity) {
        int current = stock.getOrDefault(productId, 0);
        stock.put(productId, current + quantity);
    }
}
