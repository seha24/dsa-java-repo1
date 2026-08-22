//leetCode #91

public class DecodeWays {

    public static void main(String[] args) {
        String encoded1 = "112310";
        String encoded2 = "122016";

        System.out.println(numDecodingBruteForceRecursion(encoded1));
        System.out.println(numDecodingBruteForceRecursion(encoded2));

        System.out.println("------------");
        System.out.println(numDecodingDynamicProgrammingTopDownMemoization(encoded2));

        System.out.println("------------");
        System.out.println(numDecodingDynamicProgrammingBottomUpTabulation(encoded2));

        System.out.println("------------");
        System.out.println(numDecodingDynamicProgrammingBottomUpTabulationSpaceOptimised(encoded2));
    }

    public static int numDecodingDynamicProgrammingBottomUpTabulationSpaceOptimised(String s) {
        if (s == null || s.length() == 0 || s.charAt(0) == '0') {
            return 0;
        }

        int n = s.length();

        int prev2 = 1;
        int prev1 = 1;

        for (int i = 2; i <= n; i++) {
            int current = 0;

            int oneDigit = Integer.parseInt(s.substring(i - 1, i));
            if (oneDigit >= 1 && oneDigit <= 9) {
                current += prev1;
            }

            int twoDigits = Integer.parseInt(s.substring(i - 2, i));
            if (twoDigits >= 10 && twoDigits <= 26) {
                current += prev2;
            }

            prev2 = prev1;
            prev1 = current;
        }

        return prev1;

        //Tc: O(n)
        //Sc: O(1)
    }

    public static int numDecodingDynamicProgrammingBottomUpTabulation(String s) {

        if (s == null || s.length() == 0 || s.charAt(0) == '0') {
            return 0;
        }

        int n = s.length();

        int[] dp = new int[n + 1];

        dp[0] = 1;

        dp[1] = 1;

        for (int i = 2; i <= n; i++) {

            int oneDigit = Integer.parseInt(s.substring(i - 1, i));
            if (oneDigit >= 1 && oneDigit <= 9) {
                dp[i] += dp[i - 1];
            }

            int twoDigits = Integer.parseInt(s.substring(i - 2, i));
            if (twoDigits >= 10 && twoDigits <= 26) {
                dp[i] += dp[i - 2];
            }
        }

        return dp[n];

        //Tc: O(n)
        //Sc: O(n)
    }

    public static int numDecodingDynamicProgrammingTopDownMemoization(String s) {
        Integer[] memo = new Integer[s.length()];
        return dfs(s, 0, memo);
    }

    private static int dfs(String s, int index, Integer[] memo) {
        if (index == s.length()) {
            return 1;
        }

        if (s.charAt(index) == '0') {
            return 0;
        }

        if (memo[index] != null) {
            return memo[index];
        }

        int ways = 0;

        ways += dfs(s,index + 1, memo);

        if (index + 1 < s.length()) {
            int num = Integer.parseInt(s.substring(index, index + 2));

            if (num >= 10 && num <= 26) {
                ways += dfs(s, index + 2, memo);
            }
        }

        memo[index] = ways;
        return ways;

        //Tc: O(n)
        //Sc: O(n)
    }

    public static int numDecodingBruteForceRecursion(String s) {

        return dfs(s, 0);
    }

    private static int dfs(String s, int index) {
       if (index == s.length()) {
           return 1;
       }

       if (s.charAt(index) == '0') {
           return 0;
       }

       int ways = 0;

       ways += dfs(s, index + 1);

       if (index + 1 < s.length()) {
           int num = Integer.parseInt(s.substring(index, index + 2));

            if (num >= 10 && num <= 26) {
                ways += dfs(s, index + 2);
            }
       }

       return ways;

        //Tc: O(2^n)
        //Sc: O(n)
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