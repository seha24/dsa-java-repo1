import java.util.Arrays;

public class ProductOfArrayExceptSelf {

    public static void main(String[] args) {

        int[] array1 = {1, 2, 3, 4, 5, 6, 7};

        System.out.println(Arrays.toString(productExceptSelf(array1)));

        System.out.println("----------------------------------------");
        System.out.println(Arrays.toString(productExceptSelfOptimized(array1)));

    }

    //prefixSuffixProductsApproach
    public static int[] productExceptSelf(int[] nums) {

        int n  =  nums.length;

        int[] prefixProducts = new int[n];
        int[] suffixProducts = new int[n];
        int[] result = new int[n];

        prefixProducts[0] = 1;
        for (int i = 1; i < n; i++) {
            prefixProducts[i] = prefixProducts[i - 1] * nums[i - 1];
        }

        suffixProducts[n - 1] = 1;
        for (int i = n - 2; i >= 0 ; i--) {
            suffixProducts[i] = suffixProducts[i + 1] * nums[i + 1];
        }

        for (int i = 0; i < n; i++) {
            result[i] = prefixProducts[i] * suffixProducts[i];
        }

        return result;
    }

    //prefixSuffixProductsApproachOptimized
    public static int[] productExceptSelfOptimized(int[] nums) {

        int n  =  nums.length;
        int[] result = new int[n];

        int prefixProduct = 1;
        for (int i = 0; i < n; i++) {
            result[i] = prefixProduct;
            prefixProduct = prefixProduct * nums[i];
        }

        int suffixProduct = 1;
        for (int i = n - 1; i >= 0; i--) {
            result[i] = result[i] *  suffixProduct;
            suffixProduct = suffixProduct * nums[i];
        }

        return result;
    }

}


/*
    public static void main(String[] args) {}
    public static void method1() {}
*/