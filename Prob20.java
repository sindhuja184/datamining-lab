import java.util.Arrays;

public class Prob20 {
    public static void main(String[] args) {
        // Sample data
        double[] x = {1, 2, 3, 4, 5};
        double[] y = {1, 2, 3, 4, 5};

        int n = x.length;

        // Compute means
        double sumX = 0, sumY = 0;
        for (int i = 0; i < n; i++) {
            sumX += x[i];
            sumY += y[i];
        }
        double meanX = sumX / n;
        double meanY = sumY / n;

        // Compute slope (m) and intercept (b)
        double numerator = 0;
        double denominator = 0;
        for (int i = 0; i < n; i++) {
            numerator += (x[i] - meanX) * (y[i] - meanY);
            denominator += (x[i] - meanX) * (x[i] - meanX);
        }
        double slope = numerator / denominator;
        double intercept = meanY - slope * meanX;

        System.out.printf("Slope (m) = %.4f\n", slope);
        System.out.printf("Intercept (b) = %.4f\n", intercept);

        // Delete Y (simulate)
        Arrays.fill(y, 0);

        // Recompute Y using regression line
        double[] recomputedY = new double[n];
        for (int i = 0; i < n; i++) {
            recomputedY[i] = slope * x[i] + intercept;
        }

        System.out.println("\nRecomputed Y values:");
        for (double val : recomputedY) {
            System.out.printf("%.4f ", val);
        }
    }
}
