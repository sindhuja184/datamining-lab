import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class Prob13 {
    public static double cramersV(String[] attr1, String[] attr2) {
        if (attr1.length != attr2.length) {
            throw new IllegalArgumentException("Arrays must be of equal length");
        }

        // Get unique categories
        Set<String> categories1 = new HashSet<>(Arrays.asList(attr1));
        Set<String> categories2 = new HashSet<>(Arrays.asList(attr2));

        int r = categories1.size();
        int c = categories2.size();

        // Map categories to indices
        Map<String, Integer> map1 = new HashMap<>();
        Map<String, Integer> map2 = new HashMap<>();
        int i = 0;
        for (String s : categories1) map1.put(s, i++);
        i = 0;
        for (String s : categories2) map2.put(s, i++);

        // Build contingency table
        int[][] table = new int[r][c];
        for (int k = 0; k < attr1.length; k++) {
            int row = map1.get(attr1[k]);
            int col = map2.get(attr2[k]);
            table[row][col]++;
        }

        // Compute Chi-square statistic
        int n = attr1.length;
        double chiSquare = 0.0;

        // Row and column sums
        int[] rowSum = new int[r];
        int[] colSum = new int[c];
        for (int row = 0; row < r; row++) {
            for (int col = 0; col < c; col++) {
                rowSum[row] += table[row][col];
                colSum[col] += table[row][col];
            }
        }

        // Expected frequencies & chi-square
        for (int row = 0; row < r; row++) {
            for (int col = 0; col < c; col++) {
                double expected = (double) rowSum[row] * colSum[col] / n;
                if (expected > 0) {
                    chiSquare += Math.pow(table[row][col] - expected, 2) / expected;
                }
            }
        }

        // Compute Cramér's V
        double minDim = Math.min(r - 1, c - 1);
        double cramersV = Math.sqrt((chiSquare / n) / minDim);

        return cramersV;
    }

    public static void main(String[] args) {
        String[] attr1 = {"Red", "Red", "Blue", "Green", "Green", "Blue", "Red"};
        String[] attr2 = {"Hot", "Hot", "Cold", "Warm", "Cold", "Warm", "Hot"};

        double correlation = cramersV(attr1, attr2);
        System.out.println("Cramér's V correlation: " + correlation);
    }
}
