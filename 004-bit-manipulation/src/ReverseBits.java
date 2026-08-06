//leetCode #190

public class ReverseBits {

    public static void main(String[] args) {

        int a = 357;
        System.out.println(a);
        System.out.println(Integer.toBinaryString(a));

        System.out.println("----- reversed -----");
        a = reverseBitsBruteForceApproach(a);

        System.out.println(a);
        System.out.println(Integer.toBinaryString(a));
    }

    public static int reverseBitsBruteForceApproach(int n) {

        int result = 0;

        for (int i = 0; i < 32; i++) {
            // ---- get the least significant bit (LSB) of n
            int lsb = n & 1;
            result = result << 1;

            result = result | lsb;

            n = n >>> 1;
        }

        return result;

        //Tc: O(1)
        //Sc: O(1)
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