import java.util.Arrays;

public class Prob11 {
    public static double[][] fillMissingWithMean(double[][] data) {
        int rows = data.length;
        int cols = data[0].length;
        double[][] filledData = new double[rows][cols];

        // Compute mean for each column ignoring missing values (NaN)
        double[] means = new double[cols];
        Arrays.fill(means, 0.0);

        for (int j = 0; j < cols; j++) {
            double sum = 0.0;
            int count = 0;

            for (int i = 0; i < rows; i++) {
                if (!Double.isNaN(data[i][j])) {
                    sum += data[i][j];
                    count++;
                }
            }
            means[j] = (count > 0) ? sum / count : Double.NaN;
        }

        // Fill missing values with the mean of the column
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                if (Double.isNaN(data[i][j])) {
                    filledData[i][j] = means[j];
                } else {
                    filledData[i][j] = data[i][j];
                }
            }
        }

        return filledData;
    }

    public static void main(String[] args) {
        // Example dataset with missing values represented by NaN
        double[][] data = {
            {1.0, 2.0, Double.NaN},
            {2.0, Double.NaN, 3.0},
            {Double.NaN, 4.0, 5.0},
            {3.0, 2.0, 4.0}
        };

        System.out.println("Original Data:");
        for (double[] row : data)
            System.out.println(Arrays.toString(row));

        double[][] filledData = fillMissingWithMean(data);

        System.out.println("\nData after Filling Missing Values (using Mean):");
        for (double[] row : filledData)
            System.out.println(Arrays.toString(row));
    }
}
