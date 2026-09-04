//leetCode #323

import java.util.ArrayList;
import java.util.List;

public class NumberOfConnectedComponentsInAnUndirectedGraph {

    public static void main(String[] args) {

        int[][] edges1 = {{0,1},{1,2},{2,3},{4,5}};
        int numberOfNodes = 6;

        System.out.println(countComponentsRecursiveDFS(numberOfNodes, edges1));
    }

    public static int countComponentsRecursiveDFS(int n, int[][] edges) {
        List<List<Integer>> graph = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            graph.add(new ArrayList<>());
        }

        for (int[] edge : edges) {
            graph.get(edge[0]).add(edge[1]);
            graph.get(edge[1]).add(edge[0]);
        }

        boolean[] visited = new boolean[n];
        int count = 0;

        for (int i = 0; i < n; i++) {
            if (!visited[i]){
                dfs(graph, visited, i);
                count++;
            }
        }

        return count;

        //Tc: O(n + e)
        //Sc: O(n + e)
    }

    private static void dfs(List<List<Integer>> graph, boolean[] visited, int node) {
        visited[node] = true;

        for(int neighbor : graph.get(node)){
            if (!visited[neighbor]) {
                dfs(graph, visited, neighbor);
            }
        }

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