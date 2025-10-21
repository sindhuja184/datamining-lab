import java.util.Arrays;

public class BinmoothingBoundary {
    static int[] doBoundaryBinning(int[] arr, int binSize) {
        int[] ans = new int[arr.length];
        int n = arr.length;

        for (int i = 0; i < n; i += binSize) {
            int start = arr[i];
            int end = arr[Math.min(i + binSize - 1, n - 1)];

            // Replace values in bin with nearest boundary (start or end)
            for (int j = i; j < i + binSize && j < n; j++) {
                int lowerDiff = Math.abs(arr[j] - start);
                int upperDiff = Math.abs(arr[j] - end);

                if (lowerDiff <= upperDiff) {
                    ans[j] = start;
                } else {
                    ans[j] = end;
                }
            }
        }
        return ans;
    }
    public static void main(String[] args) {
        int[] arr = { 1, 2, 3, 4, 5, 6, 7, 8, 9, 10 };
        int binSize = 2;

        int[] ans = doBoundaryBinning(arr, binSize);
        System.out.println("Original array: " + Arrays.toString(arr));
        System.out.println("After binning by boundary: " + Arrays.toString(ans));
    }
}
