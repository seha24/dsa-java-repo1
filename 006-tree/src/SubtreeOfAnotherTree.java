//leetCode #572

public class SubtreeOfAnotherTree {

    public static void main(String[] args) {

        TreeNode root1 = new TreeNode(3, new TreeNode(9), new TreeNode(20, new TreeNode(15), new TreeNode(7)));
        TreeNode subRoot1 = new TreeNode(20, new TreeNode(15), new TreeNode(7));

        System.out.println(isSubtreeRecursiveDFSPreorderPreorderApproach(root1, subRoot1));

    }

    public static boolean isSubtreeRecursiveDFSPreorderPreorderApproach(TreeNode root,
                                                                        TreeNode subRoot)
    {
        if (root == null) {
            return false;
        }

        if (SameTree.isSameTreeRecursiveDFSPreorderApproach(root, subRoot)) {
            return true;
        }

        return isSubtreeRecursiveDFSPreorderPreorderApproach(root.left, subRoot)
                || isSubtreeRecursiveDFSPreorderPreorderApproach(root.right, subRoot);


        //Tc: O(m * n)
        //Sc: O(h1 + h2)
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