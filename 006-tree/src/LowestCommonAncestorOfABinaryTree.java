//leetCode #236

import java.util.ArrayList;
import java.util.List;

public class LowestCommonAncestorOfABinaryTree {

    public static void main(String[] args) {

        TreeNode root1 = new TreeNode(3,
                new TreeNode(9),
                new TreeNode(20, new TreeNode(15), new TreeNode(7))
        );

        TreeNode node1 = lowestCommonAncestorRecursiveDFSPathComparison(root1, root1.right.left,root1.right.right);
        System.out.println(node1.val);

        TreeNode node2 = lowestCommonAncestorRecursiveDFSWithBidirectionalSubtreeSearch(root1, root1.right.left,root1.right.right);
        System.out.println(node2.val);

    }

    public static TreeNode lowestCommonAncestorRecursiveDFSPathComparison(
            TreeNode root,
            TreeNode p,
            TreeNode q)
    {
        List<TreeNode> pathToP = new ArrayList<>();
        List<TreeNode> pathToQ = new ArrayList<>();

        findPath(root, p, pathToP);
        findPath(root, q, pathToQ);

        TreeNode lca = null;
        int minLength = Math.min(pathToP.size(), pathToQ.size());

        for (int i = 0; i < minLength; i++) {
            if (pathToP.get(i) == pathToQ.get(i)) {
                lca = pathToP.get(i);
            } else {
                break;
            }
        }

        return lca;

        //Tc: O(n)
        //Sc: O(n)
    }


    public static TreeNode lowestCommonAncestorRecursiveDFSWithBidirectionalSubtreeSearch(
            TreeNode root,
            TreeNode p,
            TreeNode q)
    {
        if (root == null || root == p || root == q) {
            return root;
        }

        TreeNode left = lowestCommonAncestorRecursiveDFSWithBidirectionalSubtreeSearch(root.left, p, q);
        TreeNode right = lowestCommonAncestorRecursiveDFSWithBidirectionalSubtreeSearch(root.right, p, q);

        if (left != null && right  != null) {
            return root;
        }

        return left != null ? left : right;

        //Tc: O(n)
        //Sc: O(h)
    }


    private static boolean findPath(TreeNode root, TreeNode target, List<TreeNode> path) {
        if (root == null) {
            return false;
        }

        path.add(root);

        if (root == target) {
            return true;
        }

        if (findPath(root.left, target, path) || findPath(root.right, target, path)) {
            return true;
        }

        path.remove(path.size() - 1);

        return false;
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