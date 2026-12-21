
package Graph;

import java.util.*;

public class TopologicalSortBFS {

    public ArrayList<Integer> topoSort(ArrayList<ArrayList<Integer>> adj) {

        int v = adj.size();

        // Step 1: Calculate indegree
        int[] inDegree = new int[v];

        for (int i = 0; i < v; i++) {
            for (int num : adj.get(i)) {
                inDegree[num]++;
            }
        }

        // Step 2: Add all zero-indegree nodes to queue
        Queue<Integer> q = new ArrayDeque<>();

        for (int i = 0; i < v; i++) {
            if (inDegree[i] == 0) {
                q.offer(i);
            }
        }

        // Step 3: Process nodes using BFS
        ArrayList<Integer> ans = new ArrayList<>();

        while (!q.isEmpty()) {

            int node = q.poll();

            ans.add(node);

            for (int num : adj.get(node)) {

                inDegree[num]--;

                if (inDegree[num] == 0) {
                    q.offer(num);
                }
            }
        }

        // Step 4: Check for cycle
        if (ans.size() != v) {
            return new ArrayList<>();
        }

        return ans;
    }
}