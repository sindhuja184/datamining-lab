public class Prob17 {
    public static void main(String[] args) {
        // Sample data
        double[] data = {10, 200, 3500, 40, 500};

        int n = data.length;

        // Find the maximum absolute value
        double maxAbs = Math.abs(data[0]);
        for (int i = 1; i < n; i++) {
            if (Math.abs(data[i]) > maxAbs) {
                maxAbs = Math.abs(data[i]);
            }
        }

        // Determine the scaling factor j
        int j = 0;
        while (maxAbs / Math.pow(10, j) >= 1) {
            j++;
        }

        // Apply decimal scaling normalization
        double[] normalized = new double[n];
        for (int i = 0; i < n; i++) {
            normalized[i] = data[i] / Math.pow(10, j);
        }

        // Display results
        System.out.println("Original\tDecimal Scaled (0-1)");
        for (int i = 0; i < n; i++) {
            System.out.printf("%.2f\t\t%.4f\n", data[i], normalized[i]);
        }
        System.out.println("Scaling factor j = " + j);
    }
}
