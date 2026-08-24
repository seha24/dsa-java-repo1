//leetCode #139

import java.util.*;

public class WordBreak {

    public static void main(String[] args) {

        String str1 = "applepenapple";
        List<String> list1  = Arrays.asList("apple","pen");

        System.out.println(wordBreak(str1, list1));

    }

    public static boolean  wordBreak(String s, List<String> wordDict) {
        Set<String> wordSet = new HashSet<>(wordDict);

        boolean[] dp = new boolean[s.length() + 1];

        dp[0] = true;

        for (int i = 1; i <= s.length(); i++) {
            for (int j = 0; j < i; j++) {
                if (dp[j] && wordSet.contains(s.substring(j, i))) {
                    dp[i] = true;
                    break;
                }
            }
        }

        return dp[s.length()];

        //Tc: O(n^2)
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