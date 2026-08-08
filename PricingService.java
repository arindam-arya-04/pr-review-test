import java.util.HashMap;
import java.util.Map;

public class PricingService {

    private final Map<String, Double> priceList = new HashMap<>();

    public void setPrice(String productId, double price,double discount) {
        priceList.put(productId, price);
    }

    public double calculateTotal(String productId, int quantity) {
        double unitPrice = priceList.getOrDefault(productId, 0.0);
        return unitPrice * quantity;
    }
}
