import java.util.HashMap;
import java.util.Map;

class Cashier {
    private int customerCount;
    private final int n;
    private final int discount;
    private final Map<Integer, Integer> priceMap;

    public Cashier(int n, int discount, int[] products, int[] prices) {
        this.customerCount = 0;
        this.n = n;
        this.discount = discount;
        this.priceMap = new HashMap<>();

        for (int i = 0; i < products.length; i++) {
            priceMap.put(products[i], prices[i]);
        }
    }

    public double getBill(int[] product, int[] amount) {
        customerCount++;
        double totalBill = 0.0;

        for (int i = 0; i < product.length; i++) {
            totalBill += priceMap.get(product[i]) * amount[i];
        }

        if (customerCount % n == 0) {
            totalBill = totalBill * ((100.0 - discount) / 100.0);
        }

        return totalBill;
    }
}