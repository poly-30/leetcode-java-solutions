import java.util.*;

class Solution {
    public int maximumSaleItems(int[][] items, int budget) {
        long remBudget = budget;
        long cheapest = Long.MAX_VALUE;
        int maxFactor = 0;

        // Step 1: Find the cheapest item price and maximum factor
        for (int[] item : items) {
            maxFactor = Math.max(maxFactor, item[0]);
            cheapest = Math.min(cheapest, item[1]);
        }

        // Step 2: Count factor frequencies and accumulate multiples (Sieve style)
        int[] freq = new int[maxFactor + 1];
        for (int[] item : items) {
            freq[item[0]]++;
        }

        for (int f = 1; f <= maxFactor; f++) {
            if (freq[f] > 0) {
                for (int multiple = 2 * f; multiple <= maxFactor; multiple += f) {
                    freq[f] += freq[multiple];
                }
            }
        }

        // Step 3: Group profitable 2-for-1 opportunities by price
        TreeMap<Long, Long> costCount = new TreeMap<>();
        for (int[] item : items) {
            long cost = item[1];
            // Subtract 1 to exclude the item itself (must be distinct indices i != j)
            long validPairs = freq[item[0]] - 1;

            // Only buy for the freebie if 2 items for 'cost' beats buying 2 cheapest items
            if (validPairs > 0 && cost <= 2 * cheapest) {
                costCount.put(cost, costCount.getOrDefault(cost, 0L) + validPairs);
            }
        }

        // Step 4: Greedily buy the cheapest 2-for-1 deals first
        long totalItems = 0;
        for (Map.Entry<Long, Long> entry : costCount.entrySet()) {
            long cost = entry.getKey();
            long availablePairs = entry.getValue();

            long canBuy = Math.min(availablePairs, remBudget / cost);
            totalItems += 2 * canBuy;
            remBudget -= canBuy * cost;

            if (remBudget < cost) {
                break;
            }
        }

        // Step 5: Spend any leftover budget on single copies of the cheapest item
        totalItems += remBudget / cheapest;

        return (int) totalItems;
    }
}
