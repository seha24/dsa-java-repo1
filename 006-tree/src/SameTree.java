//leetCode #100

public class SameTree {

    public static void main(String[] args) {
        TreeNode root1 = new TreeNode(3, new TreeNode(9), new TreeNode(20, new TreeNode(15), new TreeNode(7)));
        TreeNode root2 = new TreeNode(3, new TreeNode(9), new TreeNode(20, new TreeNode(15), new TreeNode(7)));
        TreeNode root3 = new TreeNode(3, new TreeNode(15), new TreeNode(20, new TreeNode(15), new TreeNode(7)));

        System.out.println(isSameTreeRecursiveDFSPreorderApproach(root1, root2));
        System.out.println(isSameTreeRecursiveDFSPreorderApproach(root1, root3));
    }

    public static boolean isSameTreeRecursiveDFSPreorderApproach(TreeNode p, TreeNode q) {
        if (p == null && q == null) {
            return true;
        }

        if (p == null || q == null) {
            return false;
        }

        if (p.val != q.val) {
            return false;
        }

        return isSameTreeRecursiveDFSPreorderApproach(p.left, q.left)
                && isSameTreeRecursiveDFSPreorderApproach(p.right, q.right);

        //Tc: O(min(m, n))
        //Sc: O(min(h1, h2))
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