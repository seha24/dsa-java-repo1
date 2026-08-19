//leetCode #213

public class HouseRobberII {

    public static void main(String[] args) {

        int[] houses1 = {2,4,3};
        int[] houses2 = {1,2,3,1,1,2,3,1};

        System.out.println(robDynamicProgrammingBottomUpTabulation(houses1));
        System.out.println(robDynamicProgrammingBottomUpTabulation(houses2));

        System.out.println("-------------------");
        System.out.println(robDynamicProgrammingBottomUpTabulationSpaceOptimised(houses1));
        System.out.println(robDynamicProgrammingBottomUpTabulationSpaceOptimised(houses2));

    }

    public static int robDynamicProgrammingBottomUpTabulationSpaceOptimised(int[] nums) {

        int n = nums.length;

        if (n == 1) {
            return nums[0];
        }

        if (n == 2) {
            return Math.max(nums[0], nums[1]);
        }

        return Math.max(robLinear(nums, 0, n - 2), robLinear(nums, 1, n - 1));

        //Tc: O(n)
        //Sc: O(1)
    }

    private static int robLinear(int[] nums, int start, int end) {

        int prev2 = 0;
        int prev1 = 0;

        for (int i = start; i <= end ; i++) {
            int current = Math.max(prev1, prev2 + nums[i]);

            prev2 = prev1;
            prev1 = current;
        }

        return prev1;
    }

    public static int robDynamicProgrammingBottomUpTabulation(int[] nums) {

        if (nums.length == 1) {
            return nums[0];
        }

        int[] numsExcludingLast  = new int[nums.length - 1];
        int[] numsExcludingFirst = new int[nums.length - 1];

        for (int i = 0; i < nums.length - 1; i++) {
            numsExcludingLast[i]  = nums[i];
            numsExcludingFirst[i] = nums[i + 1];
        }

        return Math.max(robLinear(numsExcludingLast), robLinear(numsExcludingFirst));

        //Tc: O(n)
        //Sc: O(n)
    }

    private static int robLinear(int[] nums) {

        int prev2 = 0;
        int prev1 = 0;

        for (int i = 0; i < nums.length; i++) {
            int current = Math.max(prev1, prev2 + nums[i]);

            prev2 = prev1;
            prev1 = current;
        }

        return prev1;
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