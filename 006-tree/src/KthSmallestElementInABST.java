//leetCode #230

import java.util.ArrayList;
import java.util.List;

public class KthSmallestElementInABST {

    public static void main(String[] args) {

        TreeNode root1 = new TreeNode(10, new TreeNode(5, new TreeNode(3), new TreeNode(7)), new TreeNode(20));

        System.out.println(kthSmallestRecursiveDFSInorderWithAList(root1,1));
        System.out.println(kthSmallestRecursiveDFSInorderWithACounter(root1,1));

        System.out.println(kthSmallestRecursiveDFSInorderWithAList(root1,2));
        System.out.println(kthSmallestRecursiveDFSInorderWithACounter(root1,2));

        System.out.println(kthSmallestRecursiveDFSInorderWithAList(root1,3));
        System.out.println(kthSmallestRecursiveDFSInorderWithACounter(root1,3));

    }

    public static int kthSmallestRecursiveDFSInorderWithAList(TreeNode root, int k) {
        List<Integer> inorderList = new ArrayList<>();

        inorder(root, inorderList);

        return inorderList.get(k - 1);

        //Tc: O(n)
        //Sc: O(n)
    }

    public static int kthSmallestRecursiveDFSInorderWithACounter(TreeNode root, int k) {

        int[] count = {0};
        int[] result = {0};

        inorder(root, k, count, result);

        return result[0];

        //Tc: O(h + k)
        //Sc: O(h)
    }

    private static void inorder(TreeNode node, int k, int[] count, int[] result) {
        if (node == null) {
            return;
        }

        inorder(node.left, k, count, result);

        count[0]++;
        if (count[0] == k) {
            result[0] = node.val;
            return;
        }

        inorder(node.right, k, count, result);
    }


    private static void inorder(TreeNode node, List<Integer> list) {
        if (node == null) {
            return;
        }

        inorder(node.left, list);

        list.add(node.val);

        inorder(node.right, list);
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