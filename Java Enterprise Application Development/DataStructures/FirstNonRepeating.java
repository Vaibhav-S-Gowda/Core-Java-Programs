public class FirstNonRepeating {
    public static void main(String[] args) {
        String str = "swiss";
        int[] freq = new int[65536];

        // Count the frequency of each character
        for (int i = 0; i < str.length(); i++) {
            freq[str.charAt(i)]++;
        }

        // Find the first non-repeating character
        for (int i = 0; i < str.length(); i++) {
            if (freq[str.charAt(i)] == 1) {
                System.out.println("First non-repeating character: "
                        + str.charAt(i));
                return;
            }
        }

        System.out.println("No non-repeating character found");
    }
}