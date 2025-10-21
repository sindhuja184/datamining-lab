import java.util.*;

public class Prob24 {

    // Node class
    static class Node {
        String attribute;               // Attribute name (e.g., "Weather")
        String label;                   // Class label (e.g., "Yes" or "No")
        Map<String, Node> branches = new HashMap<>();
    }

    public static void main(String[] args) {
        // Small dataset: [Weather, Play]
        String[][] data = {
            {"Sunny", "No"},
            {"Sunny", "No"},
            {"Overcast", "Yes"},
            {"Rain", "Yes"},
            {"Rain", "No"}
        };

        Node root = buildTree(data);
        printTree(root, "");
    }

    // Build tree (only 1 attribute: Weather)
    static Node buildTree(String[][] data) {
        Node node = new Node();

        // Check if all labels are same
        String first = data[0][1];
        boolean allSame = true;
        for (String[] row : data)
            if (!row[1].equals(first))
                allSame = false;

        if (allSame) {
            node.label = first; // Leaf node
            return node;
        }

        node.attribute = "Weather";

        // Group data by attribute value
        Map<String, List<String[]>> groups = new HashMap<>();
        for (String[] row : data)
            groups.computeIfAbsent(row[0], k -> new ArrayList<>()).add(row);

        // Create branches
        for (String val : groups.keySet()) {
            List<String[]> subset = groups.get(val);
            // If pure, leaf; else majority class
            node.branches.put(val, leafNode(majorityClass(subset)));
        }

        return node;
    }

    // Create leaf node
    static Node leafNode(String label) {
        Node n = new Node();
        n.label = label;
        return n;
    }

    // Find majority class
    static String majorityClass(List<String[]> data) {
        Map<String, Integer> count = new HashMap<>();
        for (String[] row : data)
            count.put(row[1], count.getOrDefault(row[1], 0) + 1);

        return Collections.max(count.entrySet(), Map.Entry.comparingByValue()).getKey();
    }

    // Print tree
    static void printTree(Node n, String indent) {
        if (n.label != null)
            System.out.println(indent + "Class: " + n.label);
        else
            for (String val : n.branches.keySet()) {
                System.out.println(indent + n.attribute + " = " + val + " ");
                printTree(n.branches.get(val), indent + "   ");
            }
    }
}
