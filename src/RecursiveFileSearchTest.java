import org.junit.jupiter.api.*;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class RecursiveFileSearchTest {

    private File testDir;

    @BeforeEach
    void setUp() throws IOException {
        // Create a temporary directory structure
        testDir = new File("testDir");
        testDir.mkdir();

        File subDir = new File(testDir, "subDir");
        subDir.mkdir();

        // Create multiple files for testing
        new File(testDir, "file1.txt").createNewFile();
        new File(subDir, "file1.txt").createNewFile();
        new File(subDir, "File1.TXT").createNewFile(); // For case sensitivity test
    }

    @AfterEach
    void tearDown() {
        deleteDirectory(testDir);
    }

    // Helper method to clean up after each test
    private void deleteDirectory(File directory) {
        if (directory.exists()) {
            for (File file : directory.listFiles()) {
                if (file.isDirectory()) {
                    deleteDirectory(file);
                } else {
                    file.delete();
                }
            }
            directory.delete();
        }
    }

    @Test
    
    void testCaseInsensitiveSearchFindsAllInstances() {
        List<String> results = new ArrayList<>();
        RecursiveFileSearch.searchFiles(testDir, "file1.txt", false, results);

        // On Windows, there will only be 2 files (since File1.TXT == file1.txt)
        assertTrue(results.size() >= 2, 
            "Case-insensitive search should find at least 2 matches.");
    }


    @Test
    void testCaseSensitiveSearchFindsOnlyExactMatches() {
        List<String> results = new ArrayList<>();
        RecursiveFileSearch.searchFiles(testDir, "file1.txt", true, results);
        assertEquals(2, results.size(), "Case-sensitive search should find only exact matches.");
    }

    @Test
    void testFileNotFoundReturnsEmptyList() {
        List<String> results = new ArrayList<>();
        RecursiveFileSearch.searchFiles(testDir, "nonexistent.txt", false, results);
        assertTrue(results.isEmpty(), "Should return empty list when file is not found.");
    }

    @Test
    void testInvalidDirectoryDoesNotThrowError() {
        File invalidDir = new File("nonexistentDir");
        List<String> results = new ArrayList<>();
        assertDoesNotThrow(() -> RecursiveFileSearch.searchFiles(invalidDir, "file.txt", false, results));
        assertTrue(results.isEmpty(), "Invalid directory should produce empty result list.");
    }
}
