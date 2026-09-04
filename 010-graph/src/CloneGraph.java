//leetCode #133

import java.util.ArrayList;
import java.util.HashMap;

public class CloneGraph {

    public static void main(String[] args) {
        Node node1 = new Node(1);
        Node node2 = new Node(2);
        Node node3 = new Node(3);
        Node node4 = new Node(4);

        node1.neighbors.add(node2);
        node1.neighbors.add(node4);

        node2.neighbors.add(node1);
        node2.neighbors.add(node3);

        node3.neighbors.add(node2);
        node3.neighbors.add(node4);

        node4.neighbors.add(node1);
        node4.neighbors.add(node3);

        Node clonedGraph = cloneGraphRecursiveDFS(node1);

        System.out.println("Original Node 1 val: " + node1.val);
        System.out.println("Cloned Node 1 val: " + clonedGraph.val);
        System.out.println("Cloned Node 1 neighbors count: " + clonedGraph.neighbors.size());
        System.out.println("Are they different objects? " + (node1 != clonedGraph));

    }

    public static Node cloneGraphRecursiveDFS(Node node) {
        HashMap<Node, Node> visited = new HashMap<>();
        return dfs(node, visited);
    }

    private static Node dfs(Node node, HashMap<Node, Node> visited) {

        if (node == null) {
            return null;
        }

        if (visited.containsKey(node)) {
            return visited.get(node);
        }

        Node cloneNode = new Node(node.val, new ArrayList<>());
        visited.put(node, cloneNode);

        for (Node neighbor : node.neighbors) {
            Node clonedNeighbor = dfs(neighbor, visited);
            cloneNode.neighbors.add(clonedNeighbor);
        }

        return cloneNode;

        //Tc: O(V + E)
        //Sc: O(V + E)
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