class StringCompression {

    public String stringCompression(String str) {
        StringBuilder result = new StringBuilder();

        for (int i = 0; i < str.length(); i++) {
            int count = 1;

            while (i + 1 < str.length() && str.charAt(i) == str.charAt(i + 1)) {
                count++;
                i++;
            }

            result.append(str.charAt(i));
            result.append(count);
        }

        return result.toString();
    }

    public static void main(String... args) {
        String str = "aabcccccaaa";

        StringCompression obj = new StringCompression();

        System.out.println(obj.stringCompression(str));
    }
}