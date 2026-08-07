//leetCode #226

import java.util.*;

public class InvertBinaryTree {

    public static void main(String[] args) {

        TreeNode root1 = new TreeNode(3, new TreeNode(9), new TreeNode(20, new TreeNode(15), new TreeNode(7)));
        System.out.println(treeToList(root1));


        TreeNode root2 = invertTreeRecursiveDepthFirstSearchDFSPreorderApproach(root1);
        System.out.println(treeToList(root2));


        TreeNode root3 = new TreeNode(2);
        TreeNode treeNode1 = new TreeNode(1);
        TreeNode treeNode2 = new TreeNode(3);

        root3.left  = treeNode1;
        root3.right = treeNode2;

        System.out.println(treeToList(root3));

        invertTreeRecursiveDepthFirstSearchDFSPreorderApproach(root3);
        System.out.println(treeToList(root3));
    }

    public static TreeNode invertTreeRecursiveDepthFirstSearchDFSPreorderApproach(TreeNode root) {

        if (root == null) {
            return null;
        }

        TreeNode temp = root.left;

        root.left = root.right;
        root.right = temp;

        invertTreeRecursiveDepthFirstSearchDFSPreorderApproach(root.left);
        invertTreeRecursiveDepthFirstSearchDFSPreorderApproach(root.right);

        return root;

        //Tc: O(n) n number of nodes
        //Sc: O(h) space used by the recursion stack
    }


    public static List<Integer> treeToList(TreeNode root) {
        List<Integer> result = new ArrayList<>();
        if (root == null) {
            return result;
        }

        Queue<TreeNode> queue = new LinkedList<>();
        queue.offer(root);

        while (!queue.isEmpty()) {
            TreeNode current = queue.poll();
            result.add(current.val);

            if (current.left != null) {
                queue.offer(current.left);
            }
            if (current.right != null) {
                queue.offer(current.right);
            }
        }

        return result;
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