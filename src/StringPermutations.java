import java.util.*;

public class StringPermutations {

    /**
     * Recursively generates all permutations of a given string.
     *
     * @param input           The input string.
     * @param includeDuplicates Whether to include duplicate permutations.
     * @return A list of permutations.
     */
    public static List<String> generatePermutations(String input, boolean includeDuplicates) {
        List<String> result = new ArrayList<>();
        if (input == null || input.isEmpty()) {
            System.out.println("Error: Input string is empty or null.");
            return result;
        }
        permute("", input, result);

        if (!includeDuplicates) {
            // Remove duplicates using a Set
            return new ArrayList<>(new LinkedHashSet<>(result));
        }
        return result;
    }

    /**
     * Helper recursive function for generating permutations.
     */
    private static void permute(String prefix, String remaining, List<String> result) {
        if (remaining.isEmpty()) {
            result.add(prefix);
        } else {
            for (int i = 0; i < remaining.length(); i++) {
                char ch = remaining.charAt(i);
                String newPrefix = prefix + ch;
                String newRemaining = remaining.substring(0, i) + remaining.substring(i + 1);
                permute(newPrefix, newRemaining, result);
            }
        }
    }

    /**
     * Generates all permutations of a string using a non-recursive (iterative) approach.
     * This uses Heap's Algorithm.
     *
     * @param input The input string.
     * @param includeDuplicates Whether to include duplicate permutations.
     * @return A list of permutations.
     */
    public static List<String> generatePermutationsIterative(String input, boolean includeDuplicates) {
        List<String> result = new ArrayList<>();
        if (input == null || input.isEmpty()) {
            System.out.println("Error: Input string is empty or null.");
            return result;
        }

        char[] chars = input.toCharArray();
        int n = chars.length;
        int[] c = new int[n];
        result.add(new String(chars));

        int i = 0;
        while (i < n) {
            if (c[i] < i) {
                if (i % 2 == 0) {
                    swap(chars, 0, i);
                } else {
                    swap(chars, c[i], i);
                }
                result.add(new String(chars));
                c[i]++;
                i = 0;
            } else {
                c[i] = 0;
                i++;
            }
        }

        if (!includeDuplicates) {
            return new ArrayList<>(new LinkedHashSet<>(result));
        }
        return result;
    }

    /**
     * Utility method to swap two characters in a char array.
     */
    private static void swap(char[] array, int i, int j) {
        char temp = array[i];
        array[i] = array[j];
        array[j] = temp;
    }

    /**
     * Entry point for user interaction and comparison.
     */
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String input = scanner.nextLine();

        System.out.print("Include duplicate permutations? (true/false): ");
        boolean includeDuplicates = scanner.nextBoolean();

        // Recursive
        long startRecursive = System.nanoTime();
        List<String> recursiveResult = generatePermutations(input, includeDuplicates);
        long endRecursive = System.nanoTime();

        // Iterative
        long startIterative = System.nanoTime();
        List<String> iterativeResult = generatePermutationsIterative(input, includeDuplicates);
        long endIterative = System.nanoTime();

        System.out.println("\n=== Recursive Permutations ===");
        System.out.println(recursiveResult);

        System.out.println("\n=== Iterative Permutations ===");
        System.out.println(iterativeResult);

        System.out.println("\nRecursive count: " + recursiveResult.size());
        System.out.println("Iterative count: " + iterativeResult.size());

        System.out.println("\nRecursive time (ns): " + (endRecursive - startRecursive));
        System.out.println("Iterative time (ns): " + (endIterative - startIterative));

        scanner.close();
    }
}
