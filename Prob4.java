public class Prob4 {
    public static void main(String[] args) {
        double[][] data = {
            {0, 0},
            {1, 0},
            {0, 1},
            {2, 2}
        };

        int n = data.length;
        double[][] dist = new double[n][n];

        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                double sum = 0;
                for (int k = 0; k < data[i].length; k++) {
                    double diff = data[i][k] - data[j][k];
                    sum += diff * diff;
                }
                double d = Math.sqrt(sum);
                dist[i][j] = d;
                dist[j][i] = d;
            }
        }

        // Print matrix
        for (double[] row : dist) {
            for (double val : row)
                System.out.printf("%6.2f ", val);
            System.out.println();
        }
    }
}
