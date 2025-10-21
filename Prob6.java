public class Prob6 {
    //Assymetric binary
    public static double jaccardDissimilarity(int[] a, int[] b) {
        int A = 0, B = 0, C = 0;

        for (int i = 0; i < a.length; i++) {
            if (a[i] == 1 && b[i] == 1) A++;
            else if (a[i] == 1 && b[i] == 0) B++;
            else if (a[i] == 0 && b[i] == 1) C++;
            // d (0,0) ignored
        }

        // If both are all zeros, define dissimilarity as 0
        if (A + B + C == 0) return 0.0;

        return (double)(B + C) / (A + B + C);
    }

    // Compute full dissimilarity matrix
    public static double[][] computeDissimilarityMatrix(int[][] data) {
        int n = data.length;
        double[][] matrix = new double[n][n];

        for (int i = 0; i < n; i++) {
            for (int j = i; j < n; j++) {
                double d = jaccardDissimilarity(data[i], data[j]);
                matrix[i][j] = d;
                matrix[j][i] = d; // symmetric
            }
        }
        return matrix;
    }

    public static void main(String[] args) {
        // Example dataset (asymmetric binary)
        int[][] data = {
            {1, 0, 1, 0, 1},
            {1, 1, 0, 0, 1},
            {0, 1, 1, 0, 0}
        };

        double[][] dissimilarity = computeDissimilarityMatrix(data);

        System.out.println("Asymmetric Binary Dissimilarity Matrix (Jaccard):");
        for (double[] row : dissimilarity) {
            for (double val : row) {
                System.out.printf("%.3f ", val);
            }
            System.out.println();
        }
    }
}
