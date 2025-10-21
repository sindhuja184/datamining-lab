public class Prob15 {
    public static void main(String[] args) {
        // Sample data
        double[] data = {10, 20, 30, 40, 50};

        // Find min and max
        double min = data[0];
        double max = data[0];
        for (int i = 1; i < data.length; i++) {
            if (data[i] < min) min = data[i];
            if (data[i] > max) max = data[i];
        }

        // Normalize to [0, 1]
        double[] normalized = new double[data.length];
        for (int i = 0; i < data.length; i++) {
            normalized[i] = (data[i] - min) / (max - min);
        }

        // Display results
        System.out.println("Original\tNormalized (0–1)");
        for (int i = 0; i < data.length; i++) {
            System.out.printf("%.2f\t\t%.4f\n", data[i], normalized[i]);
        }
    }
}
