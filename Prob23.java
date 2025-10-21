import java.util.*;

public class Prob23 {
    static int minSupport = 2;

    public static void main(String[] args) {
        List<List<String>> transactions = Arrays.asList(
            Arrays.asList("A", "B", "C"),
            Arrays.asList("A", "C"),
            Arrays.asList("A", "D"),
            Arrays.asList("B", "C", "D"),
            Arrays.asList("B", "C")
        );

        minePatterns(transactions, new HashSet<>());
    }

    // FP-Growth mining
    static void minePatterns(List<List<String>> transactions, Set<String> suffix) {
        // Step 1: Count item frequency
        Map<String, Integer> freq = new HashMap<>();
        for (List<String> t : transactions)
            for (String i : t)
                freq.put(i, freq.getOrDefault(i, 0) + 1);

        // Step 2: Keep only frequent items
        freq.entrySet().removeIf(e -> e.getValue() < minSupport);
        if (freq.isEmpty()) return;

        // Step 3: Sort items by frequency
        List<String> items = new ArrayList<>(freq.keySet());
        items.sort((a, b) -> freq.get(b) - freq.get(a));

        // Step 4: Mine patterns recursively
        for (String i : items) {
            Set<String> newSuffix = new HashSet<>(suffix);
            newSuffix.add(i);
            System.out.println("Frequent Pattern: " + newSuffix);

            // Build conditional transactions
            List<List<String>> cond = new ArrayList<>();
            for (List<String> t : transactions) {
                if (t.contains(i)) {
                    List<String> sub = new ArrayList<>();
                    for (String x : t) if (!x.equals(i)) sub.add(x);
                    if (!sub.isEmpty()) cond.add(sub);
                }
            }

            // Recursive call
            minePatterns(cond, newSuffix);
        }
    }
}
