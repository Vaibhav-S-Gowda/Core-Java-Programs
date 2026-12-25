package programs;

/**
 * Performs basic string compression using Run-Length Encoding (RLE).
 *
 * Algorithm Overview:
 * - Iterates through consecutive characters and counts identical sequences.
 * - Appends each character followed by its repetition count to a `StringBuilder`.
 * - If the compressed string is not strictly shorter than the original string,
 *   returns the original string as required.
 *
 * Time Complexity : O(N), where N is the length of the input string.
 * Space Complexity: O(N) for constructing the compressed string output.
 */
public class StringCompression {

    /**
     * Compresses the input string using consecutive character counts.
     *
     * @param str The input string to compress.
     * @return Compressed string if shorter than original; otherwise, the original string.
     */
    public static String compress(String str) {
        if (str == null || str.length() <= 1) {
            return str;
        }

        StringBuilder compressed = new StringBuilder();
        int countConsecutive = 0;

        for (int i = 0; i < str.length(); i++) {
            countConsecutive++;

            // If next character is different or end of string is reached
            if (i + 1 >= str.length() || str.charAt(i) != str.charAt(i + 1)) {
                compressed.append(str.charAt(i));
                compressed.append(countConsecutive);
                countConsecutive = 0;
            }
        }

        return compressed.length() < str.length() ? compressed.toString() : str;
    }

    public static void main(String[] args) {
        System.out.println("==================================================");
        System.out.println("     Unit 1: String Compression Demonstration     ");
        System.out.println("==================================================");

        String[] testCases = {
            "aabcccccaaa", // Expected: a2b1c5a3
            "abcdef",      // Expected: abcdef (compressed version is longer: a1b1c1d1e1f1)
            "aabbcc",      // Expected: aabbcc (compressed version equal length: a2b2c2)
            "aaaaa",       // Expected: a5
            "a",           // Expected: a
            "",            // Expected: ""
            null           // Expected: null
        };

        for (String test : testCases) {
            String displayInput = (test == null) ? "null" : "\"" + test + "\"";
            String result = compress(test);
            String displayResult = (result == null) ? "null" : "\"" + result + "\"";

            System.out.printf("Input: %-15s | Result: %-15s%n", displayInput, displayResult);
        }
        System.out.println("==================================================");
    }
}
