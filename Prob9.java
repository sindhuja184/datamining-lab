public class Prob9 {
    //ordinal
    public static double normalizeRank(int rank, int maxRank) {
        if (maxRank == 1) return 0.0; // avoid divide by zero
        return (double)(rank - 1) / (maxRank - 1);
    }

    // Compute dissimilarity between two ordinal objects
    public static double ordinalDissimilarity(int[] a, int[] b, int[] maxRanks) {
        int p = a.length;
        double sum = 0.0;

        for (int j = 0; j < p; j++) {
            double z1 = normalizeRank(a[j], maxRanks[j]);
            double z2 = normalizeRank(b[j], maxRanks[j]);
            sum += Math.abs(z1 - z2);
        }

        return sum / p; // average absolute difference
    }

    // Compute full dissimilarity matrix
    public static double[][] computeDissimilarityMatrix(int[][] data, int[] maxRanks) {
        int n = data.length;
        double[][] matrix = new double[n][n];

        for (int i = 0; i < n; i++) {
            for (int j = i; j < n; j++) {
                double d = ordinalDissimilarity(data[i], data[j], maxRanks);
                matrix[i][j] = d;
                matrix[j][i] = d; // symmetric
            }
        }

        return matrix;
    }

    public static void main(String[] args) {
        // Example dataset: 3 objects, 3 ordinal attributes (rated 1–5)
        int[][] data = {
            {1, 3, 5},  // Poor, Good, Excellent
            {2, 4, 3},  // Fair, Very Good, Good
            {5, 1, 2}   // Excellent, Poor, Fair
        };

        // Max ranks for each attribute (all 5 here)
        int[] maxRanks = {5, 5, 5};

        double[][] dissimilarity = computeDissimilarityMatrix(data, maxRanks);

        System.out.println("Ordinal Variable Dissimilarity Matrix:");
        for (double[] row : dissimilarity) {
            for (double val : row) {
                System.out.printf("%.3f ", val);
            }
            System.out.println();
        }
    }
}
