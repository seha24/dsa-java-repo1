//leetCode #297

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class SerializeAndDeserializeBinaryTree {

    private static int index;

    public static void main(String[] args) {

        TreeNode root1 = new TreeNode(3, new TreeNode(9),
                new TreeNode(20, new TreeNode(15), new TreeNode(7)));

        String str1 = serializeRecursiveDFSPreorderWithNullMarkers(root1);
        System.out.println(str1);

        TreeNode root2 = deserializeRecursiveDFSPreorderWithNullMarkers(str1);
        System.out.println(treeToList(root2));
    }

    public static TreeNode deserializeRecursiveDFSPreorderWithNullMarkers(String data) {
        String[] nodes = data.split(",");
        index = 0;
        return deserializeHelper(nodes);

    }

    private static TreeNode deserializeHelper(String[] nodes) {
        if (nodes[index].equals("N")){
            index++;
            return null;
        }

        int nodeValue = Integer.parseInt(nodes[index]);
        TreeNode node = new TreeNode(nodeValue);
        index++;

        node.left  = deserializeHelper(nodes);
        node.right = deserializeHelper(nodes);

        return node;
    }

    public static String serializeRecursiveDFSPreorderWithNullMarkers(TreeNode root) {
        StringBuilder serializedTree = new StringBuilder();
        serializeHelper(root, serializedTree);
        return serializedTree.toString();
    }

    private static void serializeHelper(TreeNode root, StringBuilder serializedTree) {

        if (root == null) {
            serializedTree.append("N,");
            return;
        }

        serializedTree.append(root.val).append(",");

        serializeHelper(root.left, serializedTree);

        serializeHelper(root.right, serializedTree);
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

    //Tc: O(n)
    //Sc: O(n)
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