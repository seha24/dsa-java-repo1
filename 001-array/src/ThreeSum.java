//leetCode #15

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class ThreeSum {

    public static void main(String[] args) {

        int[] array1 = {1, 2, 3, 4, 5, 6, 7};
        int[] array2 = {1, 1, 0, 2, -2, 4, -5};

        System.out.println(sortAndTwoPointersApproach(array1));

        System.out.println("------------");
        System.out.println(sortAndTwoPointersApproach(array2));
    }

    /*
        []
        ------------
        [[-5, 1, 4], [-2, 0, 2], [-2, 1, 1]]
    */

    public static List<List<Integer>> sortAndTwoPointersApproach(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();

        Arrays.sort(nums);

        for (int i = 0; i < nums.length - 2; i++) {
            if (i > 0 && nums[i] == nums[i - 1]) {
                continue;
            }

            int left = i + 1;
            int right = nums.length - 1;

            while (left < right){
                int sum = nums[i] + nums[left] + nums[right];

                if (sum == 0) {
                    result.add(Arrays.asList(nums[i], nums[left], nums[right]));

                    //--- skip duplicates
                    while (left < right && nums[left] == nums[left + 1]){
                        left++;
                    }

                    //--- skip duplicates
                    while (right > left && nums[right] == nums[right - 1]) {
                        right--;
                    }

                    left++;
                    right--;

                } else if (sum < 0) {
                    left++;
                } else {
                    right--;
                }
            }
        }

        return result;
    }

}

/*
    public static void main(String[] args) {}
    public static void method1() {}
*/