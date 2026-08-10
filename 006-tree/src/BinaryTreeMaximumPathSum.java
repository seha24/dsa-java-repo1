//leetCode #124

public class BinaryTreeMaximumPathSum {

    private static int maxSum = 0;

    public static void main(String[] args) {

        TreeNode root1 = new TreeNode(-3, new TreeNode(-9),new TreeNode(-20, new TreeNode(15), new TreeNode(7)));
        TreeNode root2 = new TreeNode(-3, new TreeNode(-9),new TreeNode(20, new TreeNode(15), new TreeNode(7)));
        TreeNode root3 = new TreeNode(3, new TreeNode(9), new TreeNode(20, new TreeNode(-15), new TreeNode(-7)));
        TreeNode root4 = new TreeNode(-3, new TreeNode(-9), new TreeNode(-20, new TreeNode(-15), new TreeNode(-7)));

        System.out.println(maxPathSumRecursiveDFSPostOrderWithGlobalVariable(root1));
        System.out.println(maxPathSumRecursiveDFSPostOrderWithGlobalVariable(root2));
        System.out.println(maxPathSumRecursiveDFSPostOrderWithGlobalVariable(root3));
        System.out.println(maxPathSumRecursiveDFSPostOrderWithGlobalVariable(root4));
    }

    public static int maxPathSumRecursiveDFSPostOrderWithGlobalVariable(TreeNode root) {
        maxSum = Integer.MIN_VALUE;
        helper(root);
        return maxSum;

        //Tc: O(n)
        //Sc: O(h)
    }

    private static int helper(TreeNode node) {
        if (node == null) {
            return 0;
        }

        int lps = Math.max(helper(node.left), 0);

        int rps = Math.max(helper(node.right), 0);

        int cmp = node.val + lps + rps;

        maxSum = Math.max(maxSum, cmp);

        return  node.val + Math.max(lps, rps);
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