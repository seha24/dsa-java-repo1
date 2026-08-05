//leetCode #371

public class SumOfTwoIntegers {

    public static void main(String[] args) {

        System.out.println(getSumBitManipulationUsingXORandAND(7,8));
    }

    public static int getSumBitManipulationUsingXORandAND(int a, int b) {
        while (b != 0) {
            int sum = a ^ b;
            int carry = (a & b) << 1;

            a = sum;
            b = carry;

        }
        return a;

        //Tc: O(1) number of iterations is bounded by the numbers of bits in an integer (example 32 bits which is constant)
        //Sc: O(1) we only use a constant amount of extra space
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