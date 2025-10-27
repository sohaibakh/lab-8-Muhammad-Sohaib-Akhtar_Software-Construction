import java.io.File;
import java.util.ArrayList;
import java.util.List;

public class RecursiveFileSearch {

    /**
     * Recursively searches for all occurrences of a specified file name within a directory and its subdirectories.
     *
     * @param directory     The starting directory.
     * @param fileName      The file name to search for.
     * @param caseSensitive Whether the search is case-sensitive.
     * @param results       A list to collect all found file paths.
     */
	public static void searchFiles(File directory, String fileName, boolean caseSensitive, List<String> results) {
	    if (directory == null || !directory.exists() || !directory.isDirectory()) {
	        return;
	    }

	    File[] files = directory.listFiles();
	    if (files == null) {
	        return;
	    }

	    for (File file : files) {
	        if (file.isDirectory()) {
	            searchFiles(file, fileName, caseSensitive, results);
	        } else {
	            boolean match = caseSensitive
	                    ? file.getName().equals(fileName)
	                    : file.getName().equalsIgnoreCase(fileName);

	            if (match) {
	                results.add(file.getAbsolutePath());
	            }
	        }
	    }
	}


    /**
     * Handles searching for multiple files.
     *
     * @param directory     The base directory.
     * @param fileNames     The list of file names to search for.
     * @param caseSensitive Whether to search with case sensitivity.
     */
    public static void searchMultipleFiles(File directory, String[] fileNames, boolean caseSensitive) {
        for (String fileName : fileNames) {
            List<String> foundPaths = new ArrayList<>();
            searchFiles(directory, fileName, caseSensitive, foundPaths);

            System.out.println("\nSearching for: " + fileName);
            if (foundPaths.isEmpty()) {
                System.out.println("File not found.");
            } else {
                System.out.println("Found " + foundPaths.size() + " instance(s):");
                for (String path : foundPaths) {
                    System.out.println(" - " + path);
                }
            }
        }
    }

    public static void main(String[] args) {
        if (args.length < 3) {
            System.out.println("Usage: java RecursiveFileSearchEnhanced <directory-path> <case-sensitive:true|false> <file1> [<file2> ...]");
            return;
        }

        String directoryPath = args[0];
        boolean caseSensitive;

        try {
            caseSensitive = Boolean.parseBoolean(args[1]);
        } catch (Exception e) {
            System.out.println("Invalid case-sensitivity option. Use true or false.");
            return;
        }

        String[] fileNames = new String[args.length - 2];
        System.arraycopy(args, 2, fileNames, 0, args.length - 2);

        File directory = new File(directoryPath);
        if (!directory.exists() || !directory.isDirectory()) {
            System.out.println("Error: The specified directory does not exist or is invalid.");
            return;
        }

        searchMultipleFiles(directory, fileNames, caseSensitive);
    }
}
