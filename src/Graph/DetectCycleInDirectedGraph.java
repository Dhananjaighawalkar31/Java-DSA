package Graph;

import java.util.ArrayList;

public class DetectCycleInDirectedGraph {

    public static boolean isCyclic(ArrayList<ArrayList<Integer>> adj) {

        int v = adj.size();

        boolean[] visited = new boolean[v];
        boolean[] pathVisited = new boolean[v];

        for (int i = 0; i < v; i++) {

            if (!visited[i]) {

                if (dfs(i, adj, visited, pathVisited)) {
                    return true;
                }
            }
        }

        return false;
    }

    public static boolean dfs(int i, ArrayList<ArrayList<Integer>> adj,
                              boolean[] visited, boolean[] pathVisited) {

        visited[i] = true;
        pathVisited[i] = true;

        for (int num : adj.get(i)) {

            if (!visited[num]) {

                if (dfs(num, adj, visited, pathVisited)) {
                    return true;
                }

            } else if (pathVisited[num]) {

                return true;
            }
        }

        pathVisited[i] = false;

        return false;
    }

    public static void main(String[] args) {

        int v = 4;

        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();

        for (int i = 0; i < v; i++) {
            adj.add(new ArrayList<>());
        }

        adj.get(0).add(1);
        adj.get(1).add(2);
        adj.get(2).add(3);
        adj.get(3).add(1);

        System.out.println(isCyclic(adj));
    }
}
