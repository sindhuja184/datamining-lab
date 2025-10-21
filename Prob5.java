public class Prob5 {
     public static double manhattanDistance(double[] a, double[] b) {
        double distance = 0.0;
        for (int i = 0; i < a.length; i++) {
            distance += Math.abs(a[i] - b[i]);
        }
        return distance;
    }

    // Function to compute the full dissimilarity matrix
    public static double[][] computeDissimilarityMatrix(double[][] data) {
        int n = data.length;
        double[][] dissimilarityMatrix = new double[n][n];

        for (int i = 0; i < n; i++) {
            for (int j = i; j < n; j++) {
                double distance = manhattanDistance(data[i], data[j]);
                dissimilarityMatrix[i][j] = distance;
                dissimilarityMatrix[j][i] = distance; // Symmetric matrix
            }
        }
        return dissimilarityMatrix;
    }

    // Main method for testing
    public static void main(String[] args) {
        // Example dataset: 3 samples, each with 3 features
        double[][] data = {
            {1.0, 2.0, 3.0},
            {2.0, 3.0, 4.0},
            {5.0, 1.0, 2.0}
        };

        double[][] matrix = computeDissimilarityMatrix(data);

        System.out.println("Manhattan Dissimilarity Matrix:");
        for (double[] row : matrix) {
            for (double val : row) {
                System.out.printf("%.2f ", val);
            }
            System.out.println();
        }
    }
    
}
