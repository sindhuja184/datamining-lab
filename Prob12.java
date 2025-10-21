public class Prob12 {
     // Function to compute mean of an array
    public static double mean(double[] arr) {
        double sum = 0.0;
        for (double val : arr) {
            sum += val;
        }
        return sum / arr.length;
    }

    // Function to compute Pearson correlation coefficient
    public static double correlation(double[] x, double[] y) {
        if (x.length != y.length) {
            throw new IllegalArgumentException("Arrays must have the same length");
        }

        int n = x.length;
        double meanX = mean(x);
        double meanY = mean(y);

        double numerator = 0.0;
        double sumSqX = 0.0;
        double sumSqY = 0.0;

        for (int i = 0; i < n; i++) {
            double dx = x[i] - meanX;
            double dy = y[i] - meanY;
            numerator += dx * dy;
            sumSqX += dx * dx;
            sumSqY += dy * dy;
        }

        double denominator = Math.sqrt(sumSqX * sumSqY);
        return (denominator == 0) ? 0 : numerator / denominator;
    }

    public static void main(String[] args) {
        // Example numerical attributes
        double[] attributeX = {10, 20, 30, 40, 50};
        double[] attributeY = {15, 30, 45, 60, 75};

        double corr = correlation(attributeX, attributeY);

        System.out.printf("Correlation between the two attributes: %.4f%n", corr);

        // Interpretation
        if (corr > 0.7)
            System.out.println("→ Strong Positive Correlation");
        else if (corr > 0.3)
            System.out.println("→ Moderate Positive Correlation");
        else if (corr > 0)
            System.out.println("→ Weak Positive Correlation");
        else if (corr < -0.7)
            System.out.println("→ Strong Negative Correlation");
        else if (corr < -0.3)
            System.out.println("→ Moderate Negative Correlation");
        else if (corr < 0)
            System.out.println("→ Weak Negative Correlation");
        else
            System.out.println("→ No Correlation");
    }
}
