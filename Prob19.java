import java.util.Arrays;

public class Prob19 {
     public static double[] haarTransform(double[] input) {
        int n = input.length;
        double[] output = Arrays.copyOf(input, n);
        
        double[] temp = new double[n];

        while (n > 1) {
            for (int i = 0; i < n / 2; i++) {
                temp[i] = (output[2 * i] + output[2 * i + 1]) / Math.sqrt(2); // Approximation
                temp[n / 2 + i] = (output[2 * i] - output[2 * i + 1]) / Math.sqrt(2); // Detail
            }
            // Copy temp to output for next iteration
            for (int i = 0; i < n; i++) {
                output[i] = temp[i];
            }
            n = n / 2; // Reduce length for next iteration
        }

        return output;
    }

    public static void main(String[] args) {
        double[] vector = {4, 6, 10, 12, 14, 8, 6, 2};
        System.out.println("Original Vector: " + Arrays.toString(vector));

        double[] transformed = haarTransform(vector);
        System.out.println("Haar Wavelet Transform: " + Arrays.toString(transformed));
    }
}
