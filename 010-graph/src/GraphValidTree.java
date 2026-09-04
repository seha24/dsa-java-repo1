//leetCode #261

import java.util.ArrayList;
import java.util.List;

public class GraphValidTree {

    public static void main(String[] args) {

        int[][] edges1 = {{0,1},{0,2},{0,3},{1,4}};
        int[][] edges2 = {{0,1},{1,2},{2,3}};
        int[][] edges3 = {{0,1},{1,2},{2,3},{1,3},{1,4}};

        System.out.println(validTreeRecursiveDFS(5,edges1));
        System.out.println(validTreeRecursiveDFS(5,edges2));
        System.out.println(validTreeRecursiveDFS(5,edges3));
    }

    public static boolean validTreeRecursiveDFS(int n, int[][] edges) {
        if (edges.length != n - 1) {
            return false;
        }

        List<List<Integer>> graph = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            graph.add(new ArrayList<>());
        }

        for (int[] edge : edges) {
            graph.get(edge[0]).add(edge[1]);
            graph.get(edge[1]).add(edge[0]);
        }

        boolean[] visited = new boolean[n];

        if (hasCycle(graph, 0, -1, visited)){
            return false;
        }

        for (boolean v : visited) {
            if (!v) {
                return false;
            }
        }

        return true;

        //Tc: O(n + e)
        //Sc: O(n + e)
    }

    private static boolean hasCycle(List<List<Integer>> graph,
                                    int node, int parent, boolean[] visited)
    {
        visited[node] = true;

        for (int neighbor : graph.get(node)) {
            if (!visited[neighbor]) {
                if (hasCycle(graph, neighbor, node, visited)) {
                    return true;
                }
            } else if (neighbor != parent) {
                return true;
            }
        }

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