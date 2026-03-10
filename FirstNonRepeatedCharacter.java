public class FirstNonRepeatedCharacter {
    /**
     * Find the first non-repeated character in a string.
     * Example: "swiss" -> 'w'
     * If all characters are repeated, return '-' (null indicator).
     */
    public static char firstNonRepeatedChar(String s) {
        // Create a frequency map for all characters
        int[] charFreq = new int[26];
        
        for (char c : s.toCharArray()) {
            charFreq[c - 'a']++;
        }
        
        // Find the first character with frequency 1
        for (char c : s.toCharArray()) {
            if (charFreq[c - 'a'] == 1) {
                return c;
            }
        }
        
        return '-'; // No non-repeated character found
    }
    
    public static void main(String[] args) {
        String s1 = "swiss";
        System.out.println("First non-repeated character in \"" + s1 + "\": " + firstNonRepeatedChar(s1)); // w
        
        String s2 = "hello";
        System.out.println("First non-repeated character in \"" + s2 + "\": " + firstNonRepeatedChar(s2)); // h
        
        String s3 = "aabbcc";
        System.out.println("First non-repeated character in \"" + s3 + "\": " + firstNonRepeatedChar(s3)); // -
        
        String s4 = "abcdef";
        System.out.println("First non-repeated character in \"" + s4 + "\": " + firstNonRepeatedChar(s4)); // a
    }
}
