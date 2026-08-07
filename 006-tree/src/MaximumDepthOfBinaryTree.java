//leetCode #104

import com.sun.source.tree.Tree;

public class MaximumDepthOfBinaryTree {

    public static void main(String[] args) {
    /*
        TreeNode root =
                new TreeNode(3,
                new TreeNode(9),
                new TreeNode(20, new TreeNode(15), new TreeNode(7))
        );
    */

        TreeNode root = new TreeNode(3);
        TreeNode treeNode2 = new TreeNode(9);
        TreeNode treeNode3 = new TreeNode(20);
        TreeNode treeNode4 = new TreeNode(15);
        TreeNode treeNode5 = new TreeNode(7);

        root.left  = treeNode2;
        root.right = treeNode3;

        treeNode3.left  = treeNode4;
        treeNode3.right = treeNode5;

        System.out.println(maxDepthRecursiveDFSPostOrderApproach(root));
        System.out.println(maxDepthRecursiveDFSPostOrderApproach(null));

    }

    public static int maxDepthRecursiveDFSPostOrderApproach(TreeNode root) {
        if (root == null) {
            return 0;
        }

        int leftDepth = maxDepthRecursiveDFSPostOrderApproach(root.left);
        int rightDepth = maxDepthRecursiveDFSPostOrderApproach(root.right);

        return Math.max(leftDepth, rightDepth) + 1;

        //Tc: O(n)  every single node in the tree must be processed
        //Sc: O(h)  h is the height of the tree;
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