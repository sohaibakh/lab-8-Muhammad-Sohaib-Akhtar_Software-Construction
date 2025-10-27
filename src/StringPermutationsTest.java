import org.junit.jupiter.api.*;
import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

public class StringPermutationsTest {

    @Test
    void testBasicRecursivePermutations() {
        List<String> results = StringPermutations.generatePermutations("ABC", true);
        assertEquals(6, results.size(), "ABC should have 6 permutations.");
        assertTrue(results.containsAll(List.of("ABC", "ACB", "BAC", "BCA", "CAB", "CBA")));
    }

    @Test
    void testRecursiveWithDuplicatesExcluded() {
        List<String> results = StringPermutations.generatePermutations("AAB", false);
        assertEquals(3, results.size(), "AAB (no duplicates) should yield 3 unique permutations.");
        assertTrue(results.containsAll(List.of("AAB", "ABA", "BAA")));
    }

    @Test
    void testRecursiveEmptyString() {
        List<String> results = StringPermutations.generatePermutations("", true);
        assertTrue(results.isEmpty(), "Empty string should return empty list.");
    }

    @Test
    void testRecursiveNullInput() {
        List<String> results = StringPermutations.generatePermutations(null, true);
        assertTrue(results.isEmpty(), "Null input should safely return an empty list.");
    }

    @Test
    void testIterativeMatchesRecursive() {
        List<String> recursive = StringPermutations.generatePermutations("AB", true);
        List<String> iterative = StringPermutations.generatePermutationsIterative("AB", true);
        assertEquals(new HashSet<>(recursive), new HashSet<>(iterative),
                "Iterative and recursive outputs should match.");
    }

    @Test
    void testIterativePerformanceForLongerString() {
        long start = System.nanoTime();
        StringPermutations.generatePermutationsIterative("ABCD", true);
        long end = System.nanoTime();
        assertTrue((end - start) > 0, "Iterative algorithm should complete and return in finite time.");
    }
}
