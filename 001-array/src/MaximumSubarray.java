//leetCode #53

public class MaximumSubarray {

    public static void main(String[] args) {

        int[] array1 = {1, -9, 3, -4, 7, 1, -2, 6};
        System.out.println(maxSubArrayOptimizedBruteForceApproach(array1)); //[7, 1, -2, 6]
        System.out.println(maxSubArrayKadaneAlgorithmDynamicProgramming(array1));
    }

    public static int maxSubArrayOptimizedBruteForceApproach(int[] nums) {
        int maxSum = Integer.MIN_VALUE;

        for (int i = 0; i < nums.length; i++) {
            int currentSum = 0;

            for (int j = i; j < nums.length; j++) {
                currentSum = currentSum + nums[j];

                maxSum = Math.max(maxSum, currentSum);
            }
        }

        return maxSum;
    }

    public static int maxSubArrayKadaneAlgorithmDynamicProgramming(int[] nums) {
        int maxSum = Integer.MIN_VALUE;
        int currentSum = 0;

        for (int i = 0; i < nums.length; i++) {
            currentSum = currentSum + nums[i];

            maxSum = Math.max(maxSum, currentSum);

            if (currentSum < 0) {
                currentSum = 0;
            }
        }

        return maxSum;
    }

}


/*
    public static void main(String[] args) {}
    public static void method1() {}
*/