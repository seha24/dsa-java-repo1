// leetCode #125

public class ValidPalindrome {

    public static void main(String[] args) {

        String str1 = "#$1abc/cba1$#";
        String str2 = "#$1abc48cba1$#";

        System.out.println(isPalindromeReverseAndCompareApproach(str1));
        System.out.println(isPalindromeReverseAndCompareApproach(str2));

        System.out.println("-----------------");

        System.out.println(isPalindromeTwoPointersApproach(str1));
        System.out.println(isPalindromeTwoPointersApproach(str2));
    }


    public static boolean isPalindromeReverseAndCompareApproach(String s) {

        String cleaned = s.replaceAll("[^a-zA-Z0-9]", "").toLowerCase();

        String reversedStr = new StringBuilder(cleaned).reverse().toString();

        return cleaned.equals(reversedStr);

        //Tc: n
        //Sc: n
    }


    public static boolean isPalindromeTwoPointersApproach(String s) {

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


}

/*
    public static void main(String[] args) {}
    public static void method1() {}

    //Tc:
    //Sc:
*/