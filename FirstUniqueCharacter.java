public class FirstUniqueCharacter {
    /**
     * Find the index of the first unique character in a string.
     * Example: "leetcode" -> 0 (index of 'l')
     * If no unique character exists, return -1.
     */
    public static int firstUniqChar(String s) {
        // Create a frequency map for all characters
        int[] charFreq = new int[26];
        
        for (char c : s.toCharArray()) {
            charFreq[c - 'a']++;
        }
        
        // Find the first character with frequency 1
        for (int i = 0; i < s.length(); i++) {
            if (charFreq[s.charAt(i) - 'a'] == 1) {
                return i;
            }
        }
        
        return -1;
    }
    
    public static void main(String[] args) {
        String s1 = "leetcode";
        System.out.println("First unique character index in \"" + s1 + "\": " + firstUniqChar(s1)); // 0
        
        String s2 = "loveleetcode";
        System.out.println("First unique character index in \"" + s2 + "\": " + firstUniqChar(s2)); // 2
        
        String s3 = "aabb";
        System.out.println("First unique character index in \"" + s3 + "\": " + firstUniqChar(s3)); // -1
        
        String s4 = "a";
        System.out.println("First unique character index in \"" + s4 + "\": " + firstUniqChar(s4)); // 0
    }
}
