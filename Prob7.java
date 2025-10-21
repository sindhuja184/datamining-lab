public class Prob7 {
    //Symmetric
     public static double simpleMatchingDissimilarity(int[] a, int[] b) {
        int A = 0, B = 0, C = 0, D = 0;

        for (int i = 0; i < a.length; i++) {
            if (a[i] == 1 && b[i] == 1) A++;
            else if (a[i] == 1 && b[i] == 0) B++;
            else if (a[i] == 0 && b[i] == 1) C++;
            else if (a[i] == 0 && b[i] == 0) D++;
        }

        int total = A + B + C + D;
        if (total == 0) return 0.0; // avoid division by zero

        return (double)(B + C) / total;
    }

    // Compute full dissimilarity matrix
    public static double[][] computeDissimilarityMatrix(int[][] data) {
        int n = data.length;
        double[][] matrix = new double[n][n];

        for (int i = 0; i < n; i++) {
            for (int j = i; j < n; j++) {
                double d = simpleMatchingDissimilarity(data[i], data[j]);
                matrix[i][j] = d;
                matrix[j][i] = d; // symmetric
            }
        }
        return matrix;
    }

    public static void main(String[] args) {
        // Example symmetric binary dataset
        int[][] data = {
            {1, 0, 1, 0, 1},
            {1, 1, 0, 0, 1},
            {0, 1, 1, 0, 0}
        };

        double[][] dissimilarity = computeDissimilarityMatrix(data);

        System.out.println("Symmetric Binary Dissimilarity Matrix (Simple Matching):");
        for (double[] row : dissimilarity) {
            for (double val : row) {
                System.out.printf("%.3f ", val);
            }
            System.out.println();
        }
    }
}
