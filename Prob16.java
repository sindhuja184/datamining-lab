public class Prob16 {
    public static void main(String[] args) {
        // Sample data
        double[] data = {10, 20, 30, 40, 50};

        int n = data.length;

        // Compute mean
        double sum = 0;
        for (double val : data) {
            sum += val;
        }
        double mean = sum / n;

        // Compute standard deviation
        double varianceSum = 0;
        for (double val : data) {
            varianceSum += Math.pow(val - mean, 2);
        }
        double stdDev = Math.sqrt(varianceSum / n);

        // Apply Z-Score normalization
        double[] normalized = new double[n];
        for (int i = 0; i < n; i++) {
            normalized[i] = (data[i] - mean) / stdDev;
        }

        // Display results
        System.out.println("Original\tZ-Score Normalized");
        for (int i = 0; i < n; i++) {
            System.out.printf("%.2f\t\t%.4f\n", data[i], normalized[i]);
        }
    }
}
