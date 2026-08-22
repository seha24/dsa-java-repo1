//leetCode #1143

public class LongestCommonSubSequence {

    public static void main(String[] args) {

        String text1 = "abcde";
        String text2 = "abc";

        System.out.println(longestCommonSubsequenceBruteForceRecursion(text1, text2));
        System.out.println(longestCommonSubsequenceDynamicProgrammingTopDownMemoization(text1, text2));
        System.out.println(longestCommonSubsequenceDynamicProgrammingBottomUpTabulation(text1, text2));
    }

    public static int longestCommonSubsequenceDynamicProgrammingBottomUpTabulation
                        (String text1, String text2)
    {
        int m = text1.length();
        int n = text2.length();

        int[][] dp = new int[m + 1][n + 1];

        for (int i = 1; i <= m ; i++) {
            for (int j = 1; j <= n; j++) {
                if (text1.charAt(i - 1) == text2.charAt(j - 1)) {
                    dp[i][j] = dp[i - 1][j - 1] + 1;
                } else {
                    dp[i][j] = Math.max(dp[i - 1][j], dp[i][j - 1]);
                }
            }
        }

        return dp[m][n];

        //Tc: O(m * n)
        //Sc: O(m * n)
    }

    public static int longestCommonSubsequenceDynamicProgrammingTopDownMemoization
                            (String text1, String text2) {

        int[][] memo = new int[text1.length()][text2.length()];

        for (int i = 0; i < text1.length(); i++) {
            for (int j = 0; j < text2.length(); j++) {
                memo[i][j] = -1;
            }
        }

        return lcs(text1, text2, 0,0, memo);
    }

    private static int lcs(String text1, String text2, int i, int j, int[][] memo) {
        if (i == text1.length() || j == text2.length()) {
            return 0;
        }

        if (memo[i][j] != -1) {
            return memo[i][j];
        }

        if (text1.charAt(i) == text2.charAt(j)) {
            memo[i][j] = 1 + lcs(text1, text2, i + 1, j + 1, memo);
            return memo[i][j];
        }

        int skipText1 = lcs(text1, text2, i + 1, j, memo);
        int skipText2 = lcs(text1, text2, i, j + 1, memo);

        memo[i][j] = Math.max(skipText1, skipText2);

        return memo[i][j];

        //Tc: O(m*n)
        //Sc: O(m*n)
    }

    public static int longestCommonSubsequenceBruteForceRecursion(String text1,
                                                                  String text2)
    {
        return lcs(text1, text2, 0, 0);
    }

    private static int lcs(String text1, String text2, int i, int j) {

        if (i == text1.length() || j == text2.length()) {
            return 0;
        }

        if (text1.charAt(i) == text2.charAt(j)) {
            return 1 + lcs(text1, text2, i + 1, j + 1);
        }

        int skipText1 = lcs(text1, text2, i + 1, j);
        int skipText2 = lcs(text1, text2, i, j + 1);

        return Math.max(skipText1, skipText2);

        //Tc: O(2^(m+n))
        //Sc: O(m+n)
    }

}


/*
    //leetCode #

    public static void main(String[] args) {

    }

    public static void method1() {

    }

    //Tc: O()
    //Sc: O()
*/