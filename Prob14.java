import java.util.Random;

public class Prob14 {
    public static void main(String[] args) {
        // Define dimensions
        String[] times = {"Jan", "Feb", "Mar"};
        String[] items = {"Laptop", "Mobile"};
        String[] locations = {"Delhi", "Mumbai"};

        // Create 3D cube (time × item × location)
        int[][][] sales = new int[times.length][items.length][locations.length];

        // Fill cube with sample sales data
        Random rand = new Random();
        for (int t = 0; t < times.length; t++) {
            for (int i = 0; i < items.length; i++) {
                for (int l = 0; l < locations.length; l++) {
                    sales[t][i][l] = rand.nextInt(1000) + 100; // sales between 100–1099
                }
            }
        }

        // Display original cube
        System.out.println("=== Original Data Cube (Time × Item × Location) ===");
        for (int t = 0; t < times.length; t++) {
            for (int i = 0; i < items.length; i++) {
                System.out.println(times[t] + " | " + items[i] + " | Delhi: " 
                        + sales[t][i][0] + ", Mumbai: " + sales[t][i][1]);
            }
        }

        // Perform Roll-up on Location (sum over all locations)
        int[][] rolledUp = new int[times.length][items.length];
        for (int t = 0; t < times.length; t++) {
            for (int i = 0; i < items.length; i++) {
                int sum = 0;
                for (int l = 0; l < locations.length; l++) {
                    sum += sales[t][i][l];
                }
                rolledUp[t][i] = sum;
            }
        }

        // Display rolled-up cube
        System.out.println("\n=== Rolled-Up Data Cube (Time × Item × All_Locations) ===");
        for (int t = 0; t < times.length; t++) {
            for (int i = 0; i < items.length; i++) {
                System.out.println(times[t] + " | " + items[i] + " | All_Locations: " + rolledUp[t][i]);
            }
        }
    }
}
