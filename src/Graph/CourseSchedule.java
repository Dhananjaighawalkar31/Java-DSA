package Graph;

import java.util.*;

public class CourseSchedule {

    public boolean canFinish(int numCourses, int[][] prerequisites) {

        // Step 1: Create adjacency list
        List<List<Integer>> adj = new ArrayList<>();

        for (int i = 0; i < numCourses; i++) {
            adj.add(new ArrayList<>());
        }

        // Step 2: Build directed graph
        for (int[] pre : prerequisites) {

            int course = pre[0];
            int prereq = pre[1];

            adj.get(prereq).add(course);
        }

        // Step 3: Calculate indegree
        int[] inDegree = new int[numCourses];

        for (int i = 0; i < numCourses; i++) {
            for (int num : adj.get(i)) {
                inDegree[num]++;
            }
        }

        // Step 4: Add zero-indegree courses
        Queue<Integer> q = new ArrayDeque<>();

        for (int i = 0; i < numCourses; i++) {
            if (inDegree[i] == 0) {
                q.offer(i);
            }
        }

        // Step 5: Process courses using BFS
        int count = 0;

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

        // Step 6: Check whether all courses are completed
        return count == numCourses;
    }
}