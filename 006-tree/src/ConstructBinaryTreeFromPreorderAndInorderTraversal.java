//leetCode #105


import java.util.*;

public class ConstructBinaryTreeFromPreorderAndInorderTraversal {

    private static int preorderIndex = 0;
    private static HashMap<Integer, Integer> inorderMap = new HashMap<>();

    public static void main(String[] args) {

        int[] preorder = {3,9,20,15,7};
        int[] inorder  = {9,3,15,20,7};

        TreeNode rootNode = buildTreeRecursiveDFSPreorderWithHashmapOptimization(preorder, inorder);
        System.out.println(treeToList(rootNode));
    }

    public static TreeNode buildTreeRecursiveDFSPreorderWithHashmapOptimization(int[] preorder, int[] inorder) {
        preorderIndex = 0;
        inorderMap.clear();

        for (int i = 0; i < inorder.length; i++) {
            inorderMap.put(inorder[i], i);
        }

        return buildTreeHelper(preorder, 0, inorder.length - 1);

        //Tc: O(n)
        //Sc: O(n)
    }

    private static TreeNode buildTreeHelper(int[] preorder, int inorderStart, int inorderEnd) {

        if (inorderStart > inorderEnd) {
            return null;
        }

        int rootVal = preorder[preorderIndex++];
        TreeNode root = new TreeNode(rootVal);

        int rootIndex = inorderMap.get(rootVal);

        root.left = buildTreeHelper(preorder, inorderStart, rootIndex - 1);

        root.right = buildTreeHelper(preorder, rootIndex + 1, inorderEnd);

        return root;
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