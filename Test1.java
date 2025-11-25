import java.util.*;

public class Test1 {

    // Approach 1: Brute force
    public static Set<String> findDuplicatesBruteforce(List<String> tokens) {
        Set<String> duplicates = new HashSet<>();

        for (int i = 0; i < tokens.size(); i++) {
            for (int j = i + 1; j < tokens.size(); j++) {
                if (tokens.get(i).equals(tokens.get(j))) {
                    duplicates.add(tokens.get(i));
                }
            }
        }
        return duplicates;
    }

    public static void main(String[] args) {
        List<String> tokens = Arrays.asList(
                "how", "much", "wood", "would", "a", "woodchuck",
                "chuck", "if", "a", "woodchuck", "could", "chuck", "wood"
        );

        System.out.println("Duplicates (Brute Force): " +
                findDuplicatesBruteforce(tokens));
    }
}
