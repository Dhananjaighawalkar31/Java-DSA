package Graph;

import java.util.*;

public class DetectCycleDirectedBFS {

    public boolean isCyclic(ArrayList<ArrayList<Integer>> adj) {

        int v = adj.size();
        int[] inDegree = new int[v];

        // Calculate indegree
        for (int i = 0; i < v; i++) {
            for (int num : adj.get(i)) {
                inDegree[num]++;
            }
        }

        // Add zero-indegree nodes
        Queue<Integer> q = new ArrayDeque<>();

        for (int i = 0; i < v; i++) {
            if (inDegree[i] == 0) {
                q.offer(i);
            }
        }

        int count = 0;

        // Process using BFS
        while (!q.isEmpty()) {

            int node = q.poll();
            count++;

            for (int num : adj.get(node)) {

                inDegree[num]--;

                if (inDegree[num] == 0) {
                    q.offer(num);
                }
            }
        }

        // If all vertices are processed, no cycle exists
        return count != v;
    }
}