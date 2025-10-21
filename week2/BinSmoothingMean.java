package week2;

public class BinSmoothingMean {
    static double [] doMeanBinning(int []arr, int binSize) {
        double []ans = new double [arr.length];
        int n = arr.length;

        for(int i = 0; i < n; i += binSize) {
            int sum = 0;
            int count = 0;
            for(int j = i; j < i + binSize && j < n ; j++) {
                sum += arr[j];
                count++;
            }

            double mean = sum / (double)count;
            for(int j = i ; j < i + binSize && j < n; j++) {
                ans[j] = mean;
            }
        }
        return ans;
    }
    public static void main(String[] args) {
        int []arr = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
        int binSize = 2;

        double []ans = doMeanBinning(arr, binSize);
        System.out.println("The Required answer is ");
        for(double item : ans) {
            System.out.print(item + " ");
        }
    }
}
