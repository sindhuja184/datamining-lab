public class Prob8 {
    //categorical
     public static double categoricalDissimilarity(String[] a, String[] b) {
        int total = a.length;
        int matches = 0;

        for (int i = 0; i < total; i++) {
            if (a[i].equals(b[i])) {
                matches++;
            }
        }

        // Dissimilarity = (total - matches) / total
        return (double) (total - matches) / total;
    }

    // Compute full dissimilarity matrix
    public static double[][] computeDissimilarityMatrix(String[][] data) {
        int n = data.length;
        double[][] matrix = new double[n][n];

        for (int i = 0; i < n; i++) {
            for (int j = i; j < n; j++) {
                double d = categoricalDissimilarity(data[i], data[j]);
                matrix[i][j] = d;
                matrix[j][i] = d; // symmetric
            }
        }

        return matrix;
    }

    public static void main(String[] args) {
        // Example dataset with categorical attributes
        String[][] data = {
            {"Red", "Small", "Circle"},
            {"Blue", "Small", "Square"},
            {"Red", "Large", "Circle"},
            {"Green", "Small", "Triangle"}
        };

        double[][] dissimilarity = computeDissimilarityMatrix(data);

        System.out.println("Categorical Variable Dissimilarity Matrix:");
        for (double[] row : dissimilarity) {
            for (double val : row) {
                System.out.printf("%.3f ", val);
            }
            System.out.println();
        }
    }
}
