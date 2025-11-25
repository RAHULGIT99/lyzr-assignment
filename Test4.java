import java.util.*;
import java.util.stream.Collectors;

public class Test4 {

    // Approach 4: Using Java Counter-like grouping
    public static Set<String> findDuplicatesWithCounter(List<String> tokens) {
        Map<String, Long> frequency =
                tokens.stream().collect(Collectors.groupingBy(t -> t, Collectors.counting()));

        return frequency.entrySet()
                .stream()
                .filter(e -> e.getValue() > 1)
                .map(Map.Entry::getKey)
                .collect(Collectors.toSet());
    }

    public static void main(String[] args) {
        List<String> tokens = Arrays.asList(
                "how", "much", "wood", "would", "a", "woodchuck",
                "chuck", "if", "a", "woodchuck", "could", "chuck", "wood"
        );

        System.out.println("Duplicates (Counter Method): " +
                findDuplicatesWithCounter(tokens));
    }
}
