// leetCode #1

import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;

public class TwoSumSolution {

    public static void main(String[] args) {
        int[] array1 = {1, 2, 3, 4, 5, 6, 7};
        int targetValue = 9;


        int[] array2 = twoSumBruteForce(array1, targetValue);
        System.out.println(Arrays.toString(array2)); // [1, 6] (2 + 7)


        int[] array3 = twoSumOptimalHashMapApproach(array1, targetValue);
        System.out.println(Arrays.toString(array3)); // [3, 4] (4 + 5)


        System.out.println("------------------------------------------");
        int[] array4 = twoSumUsingSortingAndTwoPointers(array1, targetValue);
        System.out.println(Arrays.toString(array4));
    }


    public static int[] twoSumBruteForce(int[] nums, int target) {
        for (int i = 0; i < nums.length; i++) {
            for (int j = i + 1; j < nums.length; j++) {
                if (nums[i] + nums[j] == target) {
                    return new int[] { i, j };
                }
            }
        }
        return new int[] {};
    }


    public static int[] twoSumOptimalHashMapApproach(int[] nums, int target) {
        Map<Integer, Integer> numToIndex = new HashMap<>();

        for (int i = 0; i < nums.length; i++) {
            int complement = target - nums[i];

            if (numToIndex.containsKey(complement)) {
                return new int[] { numToIndex.get(complement), i };
            }

            numToIndex.put(nums[i], i);
        }

        return new int[] {};
    }


    public static int[] twoSumUsingSortingAndTwoPointers(int[] nums, int target) {
        int[][] indexedNums = new int[nums.length][2];

        for (int i = 0; i < nums.length; i++) {
            indexedNums[i][0] = nums[i];
            indexedNums[i][1] = i;
        }

        //Arrays.sort(indexedNums, (a,b) -> Integer.compare(a[0],b[0]));
        Arrays.sort(indexedNums, Comparator.comparingInt(a -> a[0]));

        int left = 0;
        int right = nums.length - 1;

        while (left < right) {
            int currentSum = indexedNums[left][0] + indexedNums[right][0];

            if (currentSum == target){
                return new int[] {indexedNums[left][1], indexedNums[right][1]};
            } else if (currentSum < target) {
                left++;
            } else {
                right--;
            }
        }

        return new int[] {};
    }

}