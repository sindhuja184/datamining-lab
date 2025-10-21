import java.util.Arrays;

public class Prob3_binsmoothingMedian {
    static double[] doMedianBinning(int[] arr, int binSize) {
        double[] ans = new double[arr.length];
        int n = arr.length;

        for (int i = 0; i < n; i += binSize) {
            // Find the elements belonging to the current bin
            int end = Math.min(i + binSize, n);
            int[] bin = Arrays.copyOfRange(arr, i, end);

            // Sort the bin to find the median
            Arrays.sort(bin);
            double median;

            int len = bin.length;
            if (len % 2 == 0) {
                median = (bin[len / 2 - 1] + bin[len / 2]) / 2.0;
            } else {
                median = bin[len / 2];
            }

            // Replace all elements in bin with the median
            for (int j = i; j < end; j++) {
                ans[j] = median;
            }
        }

        return ans;
    }
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 10, 11, 12, 20, 21, 22, 23};
        int binSize = 3;

        double[] ans = doMedianBinning(arr, binSize);
        System.out.println("Original array: " + Arrays.toString(arr));
        System.out.print("After binning by median: ");
        for (double item : ans) {
            System.out.print(item + " ");
        }
    }
}
