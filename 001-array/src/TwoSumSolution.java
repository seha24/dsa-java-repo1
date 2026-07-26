import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class TwoSumSolution {

    public static void main(String[] args) {

        int[] array1 = {1,2,3,4,5,6,7};
        int targetValue = 9;

        int[] array2= twoSumBruteForce(array1, targetValue); // 2 + 7 => [1, 6]
        System.out.println(Arrays.toString(array2));

        int[] array3 = twoSumWithEfficiency(array1,targetValue);
        System.out.println(Arrays.toString(array3)); // 4 + 5 => [3, 4]
    }

    public static int[] twoSumBruteForce(int[] nums, int target){
        for (int i = 0; i < nums.length; i++) {

            for (int j = i + 1; j < nums.length; j++) {
                if (nums[i] + nums[j] == target){
                    return  new int[] {i,j};
                }
            }

        }
        return new int[] {};
    }

    public static int[] twoSumWithEfficiency(int[] nums, int target){
        Map<Integer,Integer> numToIndex = new HashMap<>();

        for (int i = 0; i < nums.length; i++) {
            int compliment = target - nums[i] ;

            if (numToIndex.containsKey(compliment)){
                return new int[] {numToIndex.get(compliment), i};
            }

            numToIndex.put(nums[i], i);
        }

        return new int[] {};
    }



}
