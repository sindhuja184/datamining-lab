import java.util.*;

//Apriori
public class Prob22 {
    static int minSupport = 2;
    
     // Generate candidate k-itemsets from frequent (k-1)-itemsets
    public static Set<Set<String>> generateCandidates(Set<Set<String>> prevFreqItemsets, int k) {
        Set<Set<String>> candidates = new HashSet<>();
        List<Set<String>> list = new ArrayList<>(prevFreqItemsets);

        for (int i = 0; i < list.size(); i++) {
            for (int j = i + 1; j < list.size(); j++) {
                Set<String> union = new HashSet<>(list.get(i));
                union.addAll(list.get(j));
                if (union.size() == k) {
                    candidates.add(union);
                }
            }
        }
        return candidates;
    }

    public static void apriori(List<Set<String>> transactions) {
        // 1. Generate frequent 1-itemsets
        Map<Set<String>, Integer> freqItemsets = new HashMap<>();
        for (Set<String> transaction : transactions) {
            for (String item : transaction) {
                Set<String> s = new HashSet<>();
                s.add(item);
                freqItemsets.put(s, freqItemsets.getOrDefault(s, 0) + 1);
            }
        }

        // Remove infrequent 1-itemsets
        freqItemsets.entrySet().removeIf(e -> e.getValue() < minSupport);

        int k = 2;
        Map<Set<String>, Integer> prevFreqItemsets = new HashMap<>(freqItemsets);

        while (!prevFreqItemsets.isEmpty()) {
            System.out.println("Frequent " + (k - 1) + "-itemsets: " + prevFreqItemsets);

            // 2. Generate candidate k-itemsets from frequent (k-1)-itemsets
            Set<Set<String>> candidates = generateCandidates(prevFreqItemsets.keySet(), k);

            // 3. Count support for candidates
            Map<Set<String>, Integer> candidateCount = new HashMap<>();
            for (Set<String> transaction : transactions) {
                for (Set<String> candidate : candidates) {
                    if (transaction.containsAll(candidate)) {
                        candidateCount.put(candidate, candidateCount.getOrDefault(candidate, 0) + 1);
                    }
                }
            }

            // 4. Keep only frequent k-itemsets
            prevFreqItemsets = new HashMap<>();
            for (Map.Entry<Set<String>, Integer> entry : candidateCount.entrySet()) {
                if (entry.getValue() >= minSupport) {
                    prevFreqItemsets.put(entry.getKey(), entry.getValue());
                }
            }

            k++;
        }
    }

   
    public static void main(String[] args) {
        // Sample transactional dataset
        List<Set<String>> transactions = new ArrayList<>();
        transactions.add(new HashSet<>(Arrays.asList("A", "B")));
        transactions.add(new HashSet<>(Arrays.asList("A", "C")));
        transactions.add(new HashSet<>(Arrays.asList("A", "D")));
        transactions.add(new HashSet<>(Arrays.asList("B", "C")));
        transactions.add(new HashSet<>(Arrays.asList("B", "C")));

        // Run Apriori algorithm
        apriori(transactions);
    }

    
}
