//leetCode #322
import java.util.Arrays;

public class CoinChange {

    public static void main(String[] args) {

        int[] coins = {1,2,3};
        System.out.println(coinChangeDynamicProgrammingBottomUpTabulation(coins, 21));
        System.out.println(coinChangeDynamicProgrammingBottomUpTabulation(coins, 22));
        System.out.println(coinChangeDynamicProgrammingBottomUpTabulation(coins, 23));
    }

    public static int coinChangeDynamicProgrammingBottomUpTabulation(int[] coins, int amount)
    {
        int[] dp = new int[amount + 1];

        Arrays.fill(dp, amount + 1);    //placeholder value

        dp[0] = 0;

        for (int i = 1; i <= amount; i++) {

            for (int j = 0; j < coins.length; j++) {
                int coin = coins[j];

                if (coin <= i) {
                    int remainingAmount = i - coin;
                    int coinsNeededForRemaining = dp[remainingAmount];
                    int totalCoinsWithThisCoin = coinsNeededForRemaining + 1;

                    dp[i] = Math.min(dp[i], totalCoinsWithThisCoin); //previous coin choice or the initial placeholder amount
                }
            }
        }

        return dp[amount] > amount ? -1 : dp[amount];

        //Tc: O(amount * n)
        //Sc: O(amount)
    }

    public static void BruteForceRecursionApproach() {
        //recursions and computing the same subproblems repeatedly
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