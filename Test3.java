import java.util.*;

public class Test3 {

    // Approach 3: Manual dictionary
    public static Set<String> findDuplicatesWithDict(List<String> tokens) {
        Map<String, Integer> counts = new HashMap<>();

        for (String token : tokens) {
            counts.put(token, counts.getOrDefault(token, 0) + 1);
        }

        Set<String> duplicates = new HashSet<>();
        for (Map.Entry<String, Integer> entry : counts.entrySet()) {
            if (entry.getValue() > 1) {
                duplicates.add(entry.getKey());
            }
        }
        return duplicates;
    }

    public static void main(String[] args) {
        List<String> tokens = Arrays.asList(
                "how", "much", "wood", "would", "a", "woodchuck",
                "chuck", "if", "a", "woodchuck", "could", "chuck", "wood"
        );

        System.out.println("Duplicates (Dict Counting): " +
                findDuplicatesWithDict(tokens));
    }
}
