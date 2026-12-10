package Graph;

import java.util.ArrayList;
import java.util.List;

public class FindEventualSafeStates {

    public static boolean dfs(int node, int[][] graph,
                              int[] visited, int[] pathVisited, int[] check) {

        visited[node] = 1;
        pathVisited[node] = 1;
        check[node] = 0;

        for (int num : graph[node]) {

            if (visited[num] == 0) {

                if (dfs(num, graph, visited, pathVisited, check)) {
                    return true;
                }

            } else if (pathVisited[num] == 1) {

                return true;
            }
        }

        check[node] = 1;
        pathVisited[node] = 0;

        return false;
    }

    public static List<Integer> eventualSafeNodes(int[][] graph) {

        int v = graph.length;

        int[] visited = new int[v];
        int[] pathVisited = new int[v];
        int[] check = new int[v];

        for (int i = 0; i < v; i++) {

            if (visited[i] == 0) {
                dfs(i, graph, visited, pathVisited, check);
            }
        }

        List<Integer> li = new ArrayList<>();

        for (int i = 0; i < v; i++) {

            if (check[i] == 1) {
                li.add(i);
            }
        }

        return li;
    }

    public static void main(String[] args) {

        int[][] graph = {
                {1, 2},
                {2, 3},
                {5},
                {0},
                {5},
                {},
                {}
        };

        System.out.println(eventualSafeNodes(graph));
    }
}