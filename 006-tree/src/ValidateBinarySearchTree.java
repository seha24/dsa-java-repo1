//leetCode #98

public class ValidateBinarySearchTree {

    public static void main(String[] args) {

        TreeNode root1 = new TreeNode(3, new TreeNode(9), new TreeNode(20, new TreeNode(15), new TreeNode(7)));
        TreeNode root2 = new TreeNode(60, new TreeNode(20), new TreeNode(80, new TreeNode(75), new TreeNode(95)));


        System.out.println(isValidBSTRecursiveBoundsCheckingWithMinMaxRangeConstraintMethod(root1));
        System.out.println(isValidBSTRecursiveBoundsCheckingWithMinMaxRangeConstraintMethod(root2));
    }

    public static boolean isValidBSTRecursiveBoundsCheckingWithMinMaxRangeConstraintMethod(TreeNode root)
    {
        return validate(root, Long.MIN_VALUE, Long.MAX_VALUE);
    }

    private static boolean validate(TreeNode node, long minVal, long maxVal) {

        if (node == null) {
            return true;
        }

        if (node.val <= minVal || node.val >= maxVal) {
            return false;
        }

        return validate(node.left, minVal, node.val)
                && validate(node.right, node.val, maxVal);

        //Tc: O(n)
        //Sc: O(h)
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