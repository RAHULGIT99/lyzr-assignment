import java.util.*;

public class Test2 {

    // Approach 2: Using a seen set
    public static Set<String> findDuplicatesWithSet(List<String> tokens) {
        Set<String> seen = new HashSet<>();
        Set<String> duplicates = new HashSet<>();

        for (String token : tokens) {
            if (seen.contains(token)) {
                duplicates.add(token);
            } else {
                seen.add(token);
            }
        }
        return duplicates;
    }

    public static void main(String[] args) {
        List<String> tokens = Arrays.asList(
                "how", "much", "wood", "would", "a", "woodchuck",
                "chuck", "if", "a", "woodchuck", "could", "chuck", "wood"
        );

        System.out.println("Duplicates (Set Method): " +
                findDuplicatesWithSet(tokens));
    }
}
