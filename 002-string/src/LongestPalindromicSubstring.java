// leetCode #5

public class LongestPalindromicSubstring {

    public static void main(String[] args) {

        String str1 = "aba";
        String str2 = "aaabaaa";
        String str3 = "abc";

        //System.out.println(longestPalindromeCenterExpansionUsingDirectSubstringApproach(str1));
        //System.out.println(longestPalindromeCenterExpansionUsingDirectSubstringApproach(str2));
        //System.out.println(longestPalindromeCenterExpansionUsingDirectSubstringApproach(str3));

        System.out.println("------------------------------------");

        System.out.println(longestPalindromeCenterExpansionWithIndexTrackingApproach(str1));
        System.out.println(longestPalindromeCenterExpansionWithIndexTrackingApproach(str2));
        System.out.println(longestPalindromeCenterExpansionWithIndexTrackingApproach(str3));
    }

    public static String longestPalindromeCenterExpansionUsingDirectSubstringApproach(String s) {
        if (s.length() == 1) {
            return s;
        }

        String longest = "";

        for (int i = 0; i < s.length(); i++) {

            // ---- Odd-length palindromes (center at i)
            int left = i;
            int right = i;

            while (left >= 0 && right < s.length() && s.charAt(left) == s.charAt(right)){
                String currentPalindrome = s.substring(left, right + 1);

                int currentLength = currentPalindrome.length();
                if (currentLength > longest.length()){
                    longest = currentPalindrome;
                }

                left--;
                right++;
            }

            // ---- Even-length palindromes (center between i and i + 1)
            left = i;
            right = i + 1;

            while (left >= 0 && right < s.length() && s.charAt(left) == s.charAt(right)){
                String currentPalindrome = s.substring(left, right + 1);

                int currentLength = currentPalindrome.length();
                if (currentLength > longest.length()){
                    longest = currentPalindrome;
                }

                left--;
                right++;
            }
        }

        return longest;
        //Tc: n * n
        //Sc: n
    }

    public static String longestPalindromeCenterExpansionWithIndexTrackingApproach(String s) {
        if (s == null || s.length() == 0) {
            return "";
        }

        int longestPalindromeStart  = 0;
        int longestPalindromeLength = 0;

        for (int i = 0; i < s.length(); i++) {

            int left  = i;
            int right = i;
            while (left >= 0 && right < s.length() && s.charAt(left) == s.charAt(right)){
                left--;
                right++;
            }
            int oddCenterPalindromeLength = right - left - 1;


            left  = i;
            right = i + 1;
            while (left >= 0 && right < s.length() && s.charAt(left) == s.charAt(right)){
                left--;
                right++;
            }
            int evenCenterPalindromeLength = right - left - 1;

            int currentMaxLength = Math.max(oddCenterPalindromeLength, evenCenterPalindromeLength);

            if (currentMaxLength > longestPalindromeLength) {
                longestPalindromeStart = i - (currentMaxLength - 1) / 2;
                //System.out.println(i);
                //System.out.println(longestPalindromeStart);

                longestPalindromeLength = currentMaxLength;
            }
        }

        return s.substring(longestPalindromeStart, longestPalindromeStart + longestPalindromeLength);

        //Tc: n * n
        //Sc: 1
    }

}


/*
    public static void main(String[] args) {}
    public static void method1() {}

    //Tc:
    //Sc:
*/