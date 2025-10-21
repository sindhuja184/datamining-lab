import java.util.*;

public class Prob25{

    public static void main(String[] args) {
        // Simple dataset: [Weather, PlayTennis]
        String[][] data = {
            {"Sunny","No"}, {"Sunny","No"}, {"Overcast","Yes"},
            {"Rain","Yes"}, {"Rain","Yes"}, {"Rain","No"},
            {"Overcast","Yes"}, {"Sunny","No"}, {"Sunny","Yes"},
            {"Rain","Yes"}, {"Sunny","Yes"}, {"Overcast","Yes"},
            {"Overcast","Yes"}, {"Rain","No"}
        };

        // Count occurrences of each class
        Map<String, Integer> classCount = new HashMap<>();
        // Count occurrences of each feature value for each class
        Map<String, Map<String, Integer>> featureCount = new HashMap<>();
        int total = data.length;

        // Training
        for (String[] row : data) {
            String feature = row[0];
            String cls = row[1];
            classCount.put(cls, classCount.getOrDefault(cls, 0) + 1);

            featureCount.putIfAbsent(cls, new HashMap<>());
            Map<String, Integer> fMap = featureCount.get(cls);
            fMap.put(feature, fMap.getOrDefault(feature, 0) + 1);
        }

        // Test
        String testFeature = "Sunny";
        String predictedClass = null;
        double maxProb = -1;

        // Prediction
        for (String cls : classCount.keySet()) {
            double p = (double) classCount.get(cls) / total; // P(class)
            int fCount = featureCount.get(cls).getOrDefault(testFeature, 0);
            p *= (double) (fCount + 1) / (classCount.get(cls) + featureCount.get(cls).size()); // Laplace smoothing

            if (p > maxProb) {
                maxProb = p;
                predictedClass = cls;
            }
        }

        System.out.println("Predicted class for '" + testFeature + "': " + predictedClass);
    }
}
