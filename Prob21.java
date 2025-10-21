public class Prob21 {
    public static void main(String[] args) {
        // Sample income data
        double[] income = {2500, 4800, 3200, 6000, 1500, 7200, 4000};

        // Define number of bins
        int numBins = 3;

        // Find min and max
        double min = income[0], max = income[0];
        for (double val : income) {
            if (val < min) min = val;
            if (val > max) max = val;
        }

        // Compute bin width
        double binWidth = (max - min) / numBins;

        // Array to store discretized categories
        int[] categories = new int[income.length];

        // Assign each value to a bin
        for (int i = 0; i < income.length; i++) {
            int bin = (int) ((income[i] - min) / binWidth);
            if (bin == numBins) bin--; // Handle max value edge case
            categories[i] = bin + 1; // Categories start from 1
        }

        // Display results
        System.out.println("Income\tBin");
        for (int i = 0; i < income.length; i++) {
            System.out.println(income[i] + "\t" + categories[i]);
        }
    }
}
