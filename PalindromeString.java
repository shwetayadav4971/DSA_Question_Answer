public class PalindromeString {
    
    public static boolean isPalindrome(String s) {
        int left = 0;
        int right = s.length() - 1;
        
        while (left < right) {
            if (s.charAt(left) != s.charAt(right)) {
                return false;
            }
            left++;
            right--;
        }
        
        return true;
    }
  
    public static boolean isPalindromeIgnoreCaseAndSpaces(String s) {
       
        String cleaned = s.replaceAll("[^a-zA-Z0-9]", "").toLowerCase();
        
        int left = 0;
        int right = cleaned.length() - 1;
        
        while (left < right) {
            if (cleaned.charAt(left) != cleaned.charAt(right)) {
                return false;
            }
            left++;
            right--;
        }
        
        return true;
    }
    
    public static void main(String[] args) {
        String s1 = "abba";
        System.out.println("\"" + s1 + "\" is palindrome: " + isPalindrome(s1)); // true
        
        String s2 = "abc";
        System.out.println("\"" + s2 + "\" is palindrome: " + isPalindrome(s2)); // false
        
        String s3 = "racecar";
        System.out.println("\"" + s3 + "\" is palindrome: " + isPalindrome(s3)); // true
        
        String s4 = "A man, a plan, a canal: Panama";
        System.out.println("\"" + s4 + "\" is palindrome (ignoring spaces/case): " + isPalindromeIgnoreCaseAndSpaces(s4)); // true
        
        String s5 = "race a car";
        System.out.println("\"" + s5 + "\" is palindrome (ignoring spaces): " + isPalindromeIgnoreCaseAndSpaces(s5)); // false
    }
}
