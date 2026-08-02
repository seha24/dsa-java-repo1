// leetCode #3

import java.util.HashSet;
import java.util.Set;

public class LongestSubstringWithoutRepeatingCharacters {

    public static void main(String[] args) {


        String str1 = "aba";
        String str2 = "aaabaaa";
        String str3 = "abc";

        System.out.println(lengthOfLongestSubstringBruteForceOptimizedApproach(str1));
        System.out.println(lengthOfLongestSubstringBruteForceOptimizedApproach(str2));
        System.out.println(lengthOfLongestSubstringBruteForceOptimizedApproach(str3));

        System.out.println("--------------------------------------");

        System.out.println(lengthOfLongestSubstringSlidingWindowWithASetApproach(str1));
        System.out.println(lengthOfLongestSubstringSlidingWindowWithASetApproach(str2));
        System.out.println(lengthOfLongestSubstringSlidingWindowWithASetApproach(str3));

    }

    public static int lengthOfLongestSubstringBruteForceOptimizedApproach(String s) {
        if (s == null || s.length() == 0) {
            return 0;
        }

        int maxLength = 0;

        for (int i = 0; i < s.length(); i++) {
            Set<Character> seen = new HashSet<>();

            for (int j = i; j < s.length(); j++) {
                char currentChar = s.charAt(j);

                if (seen.contains(currentChar)) {
                    break;
                }

                seen.add(currentChar);
                maxLength = Math.max(maxLength, j - i + 1);
            }
        }

        return maxLength;

        //Tc: n * n
        //Sc: min(n,k)  ; n length of the string and k is the size of the characters set (bounded by ASCII characters set) => Big O(1)
    }

    public static int lengthOfLongestSubstringSlidingWindowWithASetApproach(String s) {
        if (s == null || s.length() == 0) {
            return 0;
        }

        Set<Character> seen = new HashSet<>();

        int left = 0;
        int maxLength = 0;

        for (int right = 0; right < s.length(); right++) {
            char currentChar = s.charAt(right);

            while (seen.contains(currentChar)){
                seen.remove(s.charAt(left));
                left++;
            }

            seen.add(currentChar);

            maxLength = Math.max(maxLength, right - left + 1);
        }

        return maxLength;

        //Tc: O(n)
        //Sc: O(1)
    }

}


/*
    public static void main(String[] args) {}
    public static void method1() {}

    //Tc:
    //Sc:
*/