//leetCode #647
//this approach can be adapted to leetCode problem 5

public class PalindromicSubstrings {

    public static void main(String[] args) {

        String str1 = "aabbccdd";
        String str2 = "aba";

        System.out.println(countSubstringsBruteForceApproach(str1));
        System.out.println(countSubstringsBruteForceApproach(str2));

        System.out.println("------------------------");

        System.out.println(countSubstringsCenterExpansionApproach(str1));
        System.out.println(countSubstringsCenterExpansionApproach(str2));

    }

    public static int countSubstringsBruteForceApproach(String s) {
        int count = 0;

        for (int i = 0; i < s.length(); i++) {
            for (int j = i; j < s.length(); j++) {
                String substring = s.substring(i, j + 1);

                if (isPalindrome(substring)) {
                    count++;
                }
            }
        }

        return count;

        //Tc:  n * n * n
        //Sc: (because of substring creation)
    }

    public static int countSubstringsCenterExpansionApproach(String s) {
        if (s.length() == 1) {return 1;}

        int count = 0;

        for (int i = 0; i < s.length(); i++) {
            int left = i;
            int right = i;

            while (left >= 0 && right < s.length() && s.charAt(left) == s.charAt(right)) {
                count++;
                left--;
                right++;
            }

            left = i;
            right = i + 1;

            while (left >= 0 && right < s.length() && s.charAt(left) == s.charAt(right)) {
                count++;
                left--;
                right++;
            }

        }
        return count;

        //Tc: n * n
        //Sc: 1
    }


    public static boolean isPalindrome(String s) {
        int left  = 0;
        int right = s.length() - 1;

        while (left < right) {
            if (s.charAt(left) == s.charAt(right)) {
                left++;
                right--;
            } else {
                return false;
            }
        }
        return true;
    }

    /*
    public static boolean isPalindrome(String s) {

        if (s == null || s.length() == 0) {
            return true;
        }

        int left  = 0;
        int right = s.length() - 1;

        while (left < right) {

            while ((left < right) && !Character.isLetterOrDigit(s.charAt(left))) {
                left++;
            }

            while ((left < right) && !Character.isLetterOrDigit(s.charAt(right))) {
                right--;
            }
            if (Character.toLowerCase(s.charAt(left)) != Character.toLowerCase(s.charAt(right))) {
                return false;
            }

            left++;
            right--;
        }

        return true;

        //Tc: n
        //Sc: 1
    }
    */
}

/*
    public static void main(String[] args) {}
    public static void method1() {}

    //Tc:
    //Sc:
*/