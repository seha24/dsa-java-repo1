import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class ContainsDuplicateSolution {

    public static void main(String[] args) {

        int[] array1 = {1, 2, 3, 4, 5, 6, 7, 1, 2, 3, 4, 5, 6, 7};
        int[] array2 = {1, 2, 3, 4, 5, 6, 7};

        System.out.println(containsDuplicate1(array1));
        System.out.println(containsDuplicate1(array2));

        System.out.println("---------------------------------------");
        System.out.println(containsDuplicate2(array1));
        System.out.println(containsDuplicate2(array2));

        System.out.println("---------------------------------------");
        System.out.println(containsDuplicate3(array1));
        System.out.println(containsDuplicate3(array2));

    }

    public static boolean containsDuplicate1(int[] nums) {

        for (int i = 0; i < nums.length; i++) {

            for (int j = i + 1; j < nums.length; j++) {
                if (nums[i] == nums[j])
                    return true;
            }
        }

        return false;
    }

    public static boolean containsDuplicate2(int[] nums) {
        Arrays.sort(nums);

        for (int i = 0; i < nums.length - 1; i++) {
            if (nums[i] == nums[i + 1])
            {
                return true;
            }
        }

        return false;
    }

    public static boolean containsDuplicate3(int[] nums) {
        Set<Integer> visited = new HashSet<>();

        for (int i = 0; i < nums.length; i++) {
            if (visited.contains(nums[i])){
                return true;
            }
            visited.add(nums[i]);
        }

        return false;
    }

}

    /*
    public static boolean containsDuplicate(int[] nums) {
        return false;
    }
    */
