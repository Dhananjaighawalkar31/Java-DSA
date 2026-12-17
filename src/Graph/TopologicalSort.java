package Graph;

import java.util.*;

public class TopologicalSort {

    public ArrayList<Integer> topoSort(ArrayList<ArrayList<Integer>> adj) {
        int v = adj.size();

        boolean[] visited = new boolean[v];
        Stack<Integer> st = new Stack<>();

        for (int i = 0; i < v; i++) {
            if (!visited[i]) {
                dfs(i, adj, visited, st);
            }
        }

        ArrayList<Integer> li = new ArrayList<>();

        while (!st.isEmpty()) {
            li.add(st.pop());
        }

        return li;
    }

    void dfs(int node, ArrayList<ArrayList<Integer>> adj,
             boolean[] visited, Stack<Integer> st) {

        visited[node] = true;

        for (int num : adj.get(node)) {
            if (!visited[num]) {
                dfs(num, adj, visited, st);
            }
        }

        st.push(node);
    }
}