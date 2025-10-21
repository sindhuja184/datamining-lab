public class Prob10 {
    //ratio scaled
    public static double[][] normalize(double[][] data) {
        int n = data.length;
        int m = data[0].length;
        double[][] normalized = new double[n][m];

        for (int j = 0; j < m; j++) {
            double min = Double.MAX_VALUE;
            double max = Double.MIN_VALUE;

            for (int i = 0; i < n; i++) {
                if (data[i][j] < min) min = data[i][j];
                if (data[i][j] > max) max = data[i][j];
            }

            double range = max - min;
            for (int i = 0; i < n; i++) {
                if (range == 0)
                    normalized[i][j] = 0.0; // avoid division by zero if constant column
                else
                    normalized[i][j] = (data[i][j] - min) / range;
            }
        }

        return normalized;
    }

    // Compute dissimilarity using normalized Manhattan distance
    public static double ratioDissimilarity(double[] a, double[] b) {
        double sum = 0.0;
        for (int i = 0; i < a.length; i++) {
            sum += Math.abs(a[i] - b[i]);
        }
        return sum / a.length;  // average dissimilarity
    }

    // Compute full dissimilarity matrix
    public static double[][] computeDissimilarityMatrix(double[][] data) {
        double[][] normData = normalize(data);
        int n = normData.length;
        double[][] matrix = new double[n][n];

        for (int i = 0; i < n; i++) {
            for (int j = i; j < n; j++) {
                double d = ratioDissimilarity(normData[i], normData[j]);
                matrix[i][j] = d;
                matrix[j][i] = d; // symmetric
            }
        }
        return matrix;
    }

    public static void main(String[] args) {
        // Example dataset with ratio-scaled variables (e.g., Age, Income, Weight)
        double[][] data = {
            {25, 40000, 60},
            {30, 50000, 65},
            {40, 70000, 70},
            {22, 35000, 58}
        };

        double[][] dissimilarity = computeDissimilarityMatrix(data);

        System.out.println("Ratio-Scaled Variable Dissimilarity Matrix (Normalized Manhattan):");
        for (double[] row : dissimilarity) {
            for (double val : row) {
                System.out.printf("%.3f ", val);
            }
            System.out.println();
        }
    }
}
