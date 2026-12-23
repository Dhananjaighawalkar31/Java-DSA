# Graph DSA — Complete Learning Notes

A revision guide for the 23 graph problems completed in the current `Java-DSA` roadmap. Each section explains how to recognize the pattern, how to begin, the core intuition, and representative tests.

## Quick pattern recognition

| Problem clue | Think of |
|---|---|
| Explore level by level | BFS + Queue |
| Explore deeply, then backtrack | DFS + Recursion |
| DFS without recursive calls | Iterative DFS + Stack |
| Count separate groups | Connected Components |
| Minimum steps in an unweighted graph/grid | BFS |
| Multiple sources spread simultaneously | Multi-Source BFS |
| Undirected cycle | BFS/DFS + Parent |
| Directed cycle | DFS + `visited` + `pathVisited` |
| Split vertices into two groups | Bipartite / Two-Colouring |
| Nodes that cannot reach a cycle | Eventual Safe States |
| Order tasks with prerequisites | Topological Sort |

---

## 1. Breadth First Search (BFS)

**Approach:** Queue

**Recognize it:** The problem asks for level-by-level traversal or minimum number of edges in an unweighted graph.

**How to start**
1. Identify the starting vertex.
2. Create `visited[]` and a queue.
3. Mark the start visited and enqueue it.
4. While the queue is not empty, remove a vertex and inspect its neighbours.
5. Mark each unvisited neighbour before enqueuing it.

**Intuition:** A queue is FIFO, so all vertices at the current distance are processed before vertices at the next distance.

**Basic Java pattern**
```java
Queue<Integer> q = new ArrayDeque<>();
boolean[] visited = new boolean[v];
q.offer(start);
visited[start] = true;

while (!q.isEmpty()) {
    int node = q.poll();
    for (int next : adj.get(node)) {
        if (!visited[next]) {
            visited[next] = true;
            q.offer(next);
        }
    }
}
```

**Tests**
- `0: [1,2], 1: [0,3], 2: [0,4], 3: [1], 4: [2]`, start `0` → one valid order: `[0,1,2,3,4]`.
- Disconnected graph `0—1` and `2—3`: BFS from `0` visits only `[0,1]`; use an outer loop to visit every component.

**Complexity:** `O(V + E)` time, `O(V)` auxiliary space.

---

## 2. Depth First Search (DFS) — Recursive

**Approach:** Recursion

**Recognize it:** You need to explore a component, follow paths, or visit neighbours deeply before returning.

**How to start**
1. Start at a vertex.
2. Mark it visited immediately.
3. Recursively visit each unvisited neighbour.
4. Return when no unvisited neighbour remains.

**Intuition:** DFS follows one path as far as possible. When it cannot continue, recursion backtracks.

**Basic Java pattern**
```java
void dfs(int node, List<List<Integer>> adj, boolean[] visited) {
    visited[node] = true;
    for (int next : adj.get(node)) {
        if (!visited[next]) {
            dfs(next, adj, visited);
        }
    }
}
```

**Tests:** Use the BFS graph above. One possible DFS order is `[0,1,3,2,4]`; order depends on neighbour ordering. Also test a disconnected graph to understand why an outer loop may be required.

**Complexity:** `O(V + E)` time, `O(V)` auxiliary space including recursion stack.

---

## 3. Iterative DFS

**Approach:** Stack

**Recognize it:** You want DFS behaviour without recursive calls, especially when recursion depth could be large.

**How to start**
1. Push the start vertex onto a stack and mark it visited.
2. Pop a vertex and process it.
3. Push its unvisited neighbours, marking them visited when pushed.
4. Continue until the stack is empty.

**Intuition:** A stack is LIFO, so the most recently discovered vertex is explored first.

**Basic Java pattern**
```java
Stack<Integer> st = new Stack<>();
boolean[] visited = new boolean[v];
st.push(start);
visited[start] = true;

while (!st.isEmpty()) {
    int node = st.pop();
    for (int next : adj.get(node)) {
        if (!visited[next]) {
            visited[next] = true;
            st.push(next);
        }
    }
}
```

**Tests:** Use the BFS sample graph and verify every reachable node is visited once. Try a disconnected graph as well.

**Complexity:** `O(V + E)` time, `O(V)` auxiliary space.

---

## 4. Number of Provinces

**Approach:** DFS / Connected Components

**Recognize it:** An adjacency matrix describes connections between cities, and you must count separate groups.

**How to start**
1. Treat each city as a vertex.
2. Create `visited[]`.
3. Scan every city.
4. When an unvisited city is found, increment the province count and DFS from it.
5. That DFS marks the entire province.

**Intuition:** One DFS visits one complete connected component. The number of DFS launches is the number of provinces.

**Tests**
```text
[[1,1,0],
 [1,1,0],
 [0,0,1]]  -> 2

[[1,0,0],
 [0,1,0],
 [0,0,1]]  -> 3
```

**Complexity:** `O(V²)` time for an adjacency matrix, `O(V)` auxiliary space.

---

## 5. Number of Islands (8 Directions)

**Approach:** BFS – 8 Directions

**Recognize it:** Count connected groups of land in a grid; diagonal cells also connect.

**How to start**
1. Scan each cell.
2. If it is unvisited land (`1`), increment the island count.
3. Run BFS from it, marking all connected land.
4. Continue scanning for another unvisited land cell.

**Intuition:** One BFS marks one complete island. A later unvisited land cell must belong to another island.

**Eight directions**
```java
int[] dr = {-1,-1,0,1,1,1,0,-1};
int[] dc = {0,1,1,1,0,-1,-1,-1};
```

**Tests**
```text
[[1,1,0],
 [0,1,0],
 [0,0,1]] -> 1   // diagonal connection joins the cells

[[1,0,0],
 [0,0,0],
 [0,0,1]] -> 2
```

**Complexity:** `O(R*C)` time and `O(R*C)` auxiliary space.

---

## 6. Flood Fill — BFS

**Approach:** BFS

**Recognize it:** Recolour the entire 4-directionally connected region that has the starting pixel's original colour.

**How to start**
1. Save `image[sr][sc]` as the original colour.
2. If it already equals the new colour, return immediately.
3. BFS from `(sr,sc)`.
4. Recolour valid neighbours that still have the original colour.

**Intuition:** The starting pixel belongs to a connected region of equal-colour pixels. BFS finds and recolours the whole region.

**Tests**
```text
image = [[1,1,1],
         [1,1,0],
         [1,0,1]]
start = (1,1), newColor = 2

Expected = [[2,2,2],
            [2,2,0],
            [2,0,1]]
```
Also test `[[0,0],[0,0]]` with new colour `0`: image must remain unchanged.

**Complexity:** `O(R*C)` time and `O(R*C)` auxiliary space.

---

## 7. Flood Fill — DFS

**Approach:** DFS / Recursion

**Recognize it:** Same connected-colour region as BFS Flood Fill, but use recursive exploration.

**How to start**
1. Save the original colour.
2. Return immediately if original and new colours are equal.
3. Recolour the current pixel.
4. Recursively visit its valid four-directional neighbours that still have the original colour.

**Intuition:** Each matching neighbour belongs to the same region. DFS keeps expanding until the entire region is recoloured.

**Tests:** Use the same tests as Problem 6. BFS and DFS should produce identical final images.

**Complexity:** `O(R*C)` time and up to `O(R*C)` recursion space.

---

## 8. Rotten Oranges

**Approach:** Multi-Source BFS

**Recognize it:** Several sources spread simultaneously, and you need the minimum time for the spread to reach all reachable cells.

**How to start**
1. Scan the grid and enqueue every rotten orange (`2`).
2. Count fresh oranges (`1`).
3. Process the queue level by level.
4. Each fresh neighbour becomes rotten and is enqueued.
5. Each BFS level represents one minute.
6. If fresh oranges remain at the end, return `-1`.

**Intuition:** All rotten oranges spread at the same time. Starting BFS from every rotten orange models simultaneous spread.

**Tests**
```text
[[2,1,1],
 [1,1,0],
 [0,1,1]] -> 4

[[2,1,1],
 [0,1,1],
 [1,0,1]] -> -1

[[0,2]] -> 0
```

**Complexity:** `O(R*C)` time and `O(R*C)` auxiliary space.

---

## 9. Undirected Graph Cycle Detection

**Approach:** BFS + Parent

**Recognize it:** The graph is undirected and you must detect whether a cycle exists.

**How to start**
1. Run BFS from every unvisited vertex.
2. Store `(node,parent)` in the queue.
3. For each neighbour:
   - If unvisited, mark it and enqueue it with the current node as parent.
   - If already visited and it is not the parent, a cycle exists.
4. Check every component.

**Intuition:** In an undirected graph, seeing the parent again is expected because edges work in both directions. A visited neighbour other than the parent indicates another route and a cycle.

**Tests**
- Edges `0-1, 1-2, 2-0` → `true`.
- Edges `0-1, 1-2, 2-3` → `false`.
- Disconnected edges `0-1` and `2-3, 3-4, 4-2` → `true`.

**Complexity:** `O(V+E)` time and `O(V)` auxiliary space.

---

## 10. Bipartite Graph

**Approach:** BFS – Two-Colouring

**Recognize it:** Can vertices be split into two groups so every edge connects opposite groups?

**How to start**
1. Use a colour array: `0` = uncoloured, `1` and `-1` = the two groups.
2. Start BFS from each uncoloured component.
3. Colour each uncoloured neighbour opposite to the current vertex.
4. If an edge joins equal colours, return `false`.
5. Otherwise return `true`.

**Intuition:** Every edge must cross between the two groups. A same-colour edge makes the split impossible.

**Tests**
```text
[[1,3],[0,2],[1,3],[0,2]] -> true
[[1,2],[0,2],[0,1]]       -> false
```

**Complexity:** `O(V+E)` time and `O(V)` auxiliary space.

---

## 11. Distance of Nearest 1 in Grid

**Approach:** Multi-Source BFS

**Recognize it:** For every cell, find the shortest distance to the nearest cell containing `1`.

**How to start**
1. Create a distance/visited matrix.
2. Enqueue every cell containing `1`, with distance `0`.
3. Run BFS from all these sources together.
4. When an unvisited neighbour is reached, set its distance to current distance + 1.

**Intuition:** Every `1` is a source. Multi-source BFS expands from all sources together; the first time a cell is reached is its minimum distance to any source.

**Tests**
```text
[[0,1,1],
 [1,0,0],
 [0,0,1]]
->
[[1,0,0],
 [0,1,1],
 [1,1,0]]

[[1,0,0]] -> [[0,1,2]]
```

**Complexity:** `O(R*C)` time and `O(R*C)` auxiliary space.

---

## 12. Surrounded Regions

**Approach:** Boundary DFS

**Recognize it:** Flip `O` regions to `X`, except regions connected to the board boundary.

**How to start**
1. Run DFS from every boundary `O`.
2. Temporarily mark all boundary-connected `O` cells as safe (for example, `T`).
3. Scan the board:
   - Convert remaining `O` to `X`.
   - Convert `T` back to `O`.

**Intuition:** An `O` region is surrounded only if it cannot reach the boundary. Boundary-connected regions must be preserved.

**Tests**
```text
XXXX    XXXX
XOOX -> XXXX
XXOX    XXXX
XOXX    XOXX
```
Also test a one-cell board `[['O']]` → unchanged.

**Complexity:** `O(R*C)` time and `O(R*C)` worst-case auxiliary space.

---

## 13. Number of Enclaves

**Approach:** Boundary DFS

**Recognize it:** Count land cells that cannot reach the grid boundary through connected land.

**How to start**
1. Start DFS from every boundary land cell (`1`).
2. Mark all land connected to the boundary.
3. Count the land cells that remain unvisited.

**Intuition:** Boundary-connected land can escape. The remaining unvisited land cells are enclaves.

**Tests**
```text
[[0,0,0,0],
 [1,0,1,0],
 [0,1,1,0],
 [0,0,0,0]] -> 3

[[0,0,0,0],
 [1,1,1,0],
 [0,1,0,0],
 [0,0,0,0]] -> 0
```

**Complexity:** `O(R*C)` time and `O(R*C)` worst-case auxiliary space.

---

## 14. Connected Cells in a Grid

**Approach:** DFS – 8 Directions

**Recognize it:** Find connected regions of `1`s, where diagonal neighbours count, and return the largest region size.

**How to start**
1. Scan every cell.
2. When an unvisited `1` is found, start a new DFS.
3. Count cells visited in that component.
4. Update the maximum component size.
5. Continue scanning.

**Intuition:** One DFS visits exactly one connected region. Its visit count is that region's size.

**Eight directions**
```java
int[] dr = {-1,-1,0,1,1,1,0,-1};
int[] dc = {0,1,1,1,0,-1,-1,-1};
```

**Tests**
```text
[[1,1,0],
 [0,1,1],
 [0,0,1]] -> 5

[[1,0,0],
 [0,1,0],
 [0,0,1]] -> 3
```

**Complexity:** `O(R*C)` time and `O(R*C)` auxiliary space.

---

## 15. Is Graph Bipartite? — LeetCode 785

**Approach:** BFS – Two-Colouring

This is another exercise of the bipartite pattern from Problem 10, using LeetCode's adjacency-list format.

**How to start**
1. Use `colour[]`: `0` means uncoloured; `1` and `-1` are opposite groups.
2. Start BFS from each uncoloured node.
3. Give every uncoloured neighbour the opposite colour.
4. If a neighbour already has the same colour as the current node, return `false`.
5. If every component passes, return `true`.

**Intuition:** Every edge must connect opposite colours. A conflict means the graph is not bipartite.

**Tests**
```text
[[1,3],[0,2],[1,3],[0,2]] -> true
[[1,2,3],[0,2],[0,1,3],[0,2]] -> false
[[],[2],[1],[]] -> true
```

**Complexity:** `O(V+E)` time and `O(V)` auxiliary space.

---

## 16. Detect Cycle in a Directed Graph — GFG

**Approach:** DFS – `visited` + `pathVisited`

**Recognize it:** The graph is directed. You need to know whether a path can return to a vertex that is still in the current DFS recursion path.

**How to start**
1. Create `visited[]` for nodes explored before.
2. Create `pathVisited[]` for nodes in the current recursion path.
3. Start DFS from every unvisited node.
4. On entry, mark both arrays.
5. If a neighbour is unvisited, recurse.
6. If a neighbour is already in `pathVisited`, a cycle exists.
7. On normal completion, clear `pathVisited[node]`.

**Intuition:** In a directed graph, an old visited node does not automatically mean a cycle. A back edge to a node in the current recursion path does.

**Tests**
- `0->1, 1->2, 2->3, 3->1` → `true`.
- `0->1, 1->2, 2->3` → `false`.
- Disconnected cycle `2->3, 3->4, 4->2` → `true`.

**Complexity:** `O(V+E)` time and `O(V)` auxiliary space including recursion.

---

## 17. Find Eventual Safe States — LeetCode 802

**Approach:** DFS – Cycle Detection

**Recognize it:** A node is safe when every possible path from it eventually reaches a terminal node. A node that is in a cycle or can reach a cycle is unsafe.

**How to start**
1. Create `visited[]`, `pathVisited[]`, and `check[]`.
2. Treat a node as unsafe until its outgoing paths are proven safe.
3. Explore all outgoing neighbours.
4. If a neighbour leads to a cycle, the current node is unsafe too.
5. If every neighbour finishes without a cycle, mark the current node safe.
6. Collect nodes with `check[node] == 1` in ascending order.

**Intuition:** A node is unsafe if it belongs to a cycle or can reach one. A node is safe only if every possible path eventually terminates.

**Tests**
```text
graph = [[1,2],[2,3],[5],[0],[5],[],[]]
Expected = [2,4,5,6]

graph = [[1,2,3,4],[1,2],[3,4],[0,4],[]]
Expected = [4]
```

**Remember**
- `visited` means explored before.
- `pathVisited` means currently in this DFS path.
- `check` records whether a node is confirmed safe.

**Complexity:** `O(V+E)` time and `O(V)` auxiliary space.

---

## 18. Find All Groups of Farmland — LeetCode 1992

**Approach:** Iterative DFS – Connected Components

**Recognize it:** Find separate rectangular farmland groups and return each group's top-left and bottom-right coordinates.

**How to start**
1. Scan the grid row by row, then column by column.
2. The first unvisited `1` of a group is its top-left cell.
3. Start iterative DFS with a stack.
4. Visit all 4-directionally connected farmland cells.
5. Track the maximum row and maximum column.
6. Add `[startRow, startCol, maxRow, maxCol]` to the result.
7. Convert `List<int[]>` to `int[][]`.

**Intuition:** One DFS finds one complete farmland group. Because the grid is scanned top-to-bottom and left-to-right, the first unvisited cell is the group's top-left corner. The maximum row and column give its bottom-right corner.

**Tests**
```text
[[1,0,0],
 [0,1,1],
 [0,1,1]]
-> [[0,0,0,0], [1,1,2,2]]

[[1,1],
 [1,1]]
-> [[0,0,1,1]]

[[0]] -> []

[[1,0,1],
 [1,0,1],
 [0,0,0]]
-> [[0,0,1,0], [0,2,1,2]]
```

**Java conversion reminder**
```java
List<int[]> result = new ArrayList<>();
result.add(new int[]{startRow, startCol, maxRow, maxCol});
return result.toArray(new int[0][]);
```

**Complexity:** `O(R*C)` time and `O(R*C)` auxiliary space.

---

## 19. Topological Sort — GFG

**Approach:** DFS + Stack

**Recognize it:** A directed acyclic graph (DAG) needs an ordering where for every edge `u -> v`, `u` appears before `v`.

**How to start**
1. Create `visited[]` and an empty stack.
2. Run DFS from every unvisited vertex.
3. Visit all unvisited outgoing neighbours first.
4. After all neighbours finish, push the current node onto the stack.
5. Pop the stack to get the topological ordering.

**Intuition:** A node is pushed only after its outgoing neighbours have finished. Reversing this finishing order places prerequisites before the nodes that depend on them.

**Test**
```text
V = 6
Edges:
5 -> 2
5 -> 0
4 -> 0
4 -> 1
2 -> 3
3 -> 1

One valid output: [5,4,2,3,1,0]
```
Other valid orders may exist. Check every edge `u -> v`: `u` must appear before `v`.

**Important:** This DFS implementation assumes a DAG; it does not detect cycles. A directed graph containing a cycle has no topological ordering.

**Complexity:** `O(V+E)` time and `O(V)` auxiliary space.


---

## 20. Topological Sort using BFS — Kahn's Algorithm

**Approach:** BFS – Indegree + Queue

**Recognize it:** A directed acyclic graph (DAG) needs an ordering where every vertex appears before all vertices it points to.

**How to start**
1. Build or use the adjacency list.
2. Calculate the indegree of every vertex (number of incoming edges).
3. Add every vertex with indegree `0` to a queue.
4. Repeatedly remove a vertex, append it to the answer, and reduce the indegree of each outgoing neighbour.
5. Whenever a neighbour's indegree becomes `0`, enqueue it.
6. The answer is the topological ordering. If fewer than `V` vertices are processed, the graph contains a cycle.

**Intuition:** A vertex with indegree `0` has no remaining prerequisites, so it is safe to place next. Removing it effectively removes its outgoing edges, which may make more vertices ready.

**Basic Java pattern**
```java
int[] indegree = new int[v];
for (int node = 0; node < v; node++) {
    for (int next : adj.get(node)) {
        indegree[next]++;
    }
}

Queue<Integer> queue = new ArrayDeque<>();
for (int node = 0; node < v; node++) {
    if (indegree[node] == 0) queue.offer(node);
}

List<Integer> order = new ArrayList<>();
while (!queue.isEmpty()) {
    int node = queue.poll();
    order.add(node);
    for (int next : adj.get(node)) {
        indegree[next]--;
        if (indegree[next] == 0) queue.offer(next);
    }
}

// A DAG has a topological ordering containing all V vertices.
if (order.size() != v) {
    // A directed cycle exists.
}
```

**Test**
```text
V = 6
Edges: 5->2, 5->0, 4->0, 4->1, 2->3, 3->1
One valid order: [4,5,2,0,3,1]
```
Other valid orders may exist. For every edge `u -> v`, `u` must appear before `v`.

**Complexity:** `O(V+E)` time and `O(V)` auxiliary space (excluding the adjacency list).

---

## 21. Detect Cycle in a Directed Graph using BFS

**Approach:** BFS – Kahn's Algorithm

**Recognize it:** You need to determine whether a directed graph contains a cycle, using indegrees rather than DFS recursion-path tracking.

**How to start**
1. Calculate every vertex's indegree.
2. Enqueue all vertices whose indegree is `0`.
3. Process the queue, counting each removed vertex.
4. Reduce the indegree of each outgoing neighbour and enqueue it when the indegree becomes `0`.
5. If the processed count is smaller than `V`, at least one directed cycle exists.

**Intuition:** Vertices in a directed cycle cannot become available by removing zero-indegree vertices: each still depends on another vertex in that cycle. Therefore, the queue-based process cannot remove every vertex.

**Basic Java pattern**
```java
int processed = 0;
while (!queue.isEmpty()) {
    int node = queue.poll();
    processed++;
    for (int next : adj.get(node)) {
        indegree[next]--;
        if (indegree[next] == 0) queue.offer(next);
    }
}
return processed != v;
```

**Tests**
- `0 -> 1 -> 2 -> 3` → `false` (no cycle).
- `0 -> 1 -> 2 -> 0` → `true` (cycle).
- A disconnected graph with one acyclic component and one cyclic component → `true`.
- A graph consisting only of isolated vertices → `false`.

**Complexity:** `O(V+E)` time and `O(V)` auxiliary space.

---

## 22. Course Schedule — LeetCode 207

**Approach:** BFS – Kahn's Algorithm / Cycle Detection

**Recognize it:** Each prerequisite pair `[course, prerequisite]` means the prerequisite must be completed before the course. Determine whether all courses can be completed.

**How to start**
1. Create one graph vertex for each course (`0` to `numCourses - 1`).
2. For each pair `[course, prerequisite]`, add the directed edge `prerequisite -> course`.
3. Calculate indegrees and enqueue all courses with indegree `0`.
4. Process courses with Kahn's BFS, counting how many are completed.
5. Return `true` only if the processed count equals `numCourses`.

**Intuition:** A course with indegree `0` has no outstanding prerequisites. If a dependency cycle exists, the courses in that cycle can never become available, so not all courses can be processed.

**Important edge direction:** For `[a,b]`, add `b -> a`, not `a -> b`.

**Tests**
```text
numCourses = 2, prerequisites = [[1,0]]
-> true

numCourses = 2, prerequisites = [[1,0],[0,1]]
-> false

numCourses = 3, prerequisites = []
-> true

numCourses = 1, prerequisites = [[0,0]]
-> false
```

**Complexity:** `O(V+E)` time and `O(V+E)` space including the adjacency list.

---

## 23. Course Schedule II — LeetCode 210

**Approach:** BFS – Kahn's Algorithm / Topological Ordering

**Recognize it:** The prerequisite relationships are given as in Course Schedule I, but instead of returning whether completion is possible, return an order in which to take every course.

**How to start**
1. Build the directed graph using `prerequisite -> course` for each pair `[course, prerequisite]`.
2. Calculate indegrees.
3. Enqueue every course with indegree `0`.
4. Process the queue. Each removed course is appended to the answer array.
5. Reduce the indegree of its outgoing neighbours and enqueue any neighbour whose indegree reaches `0`.
6. If the number of processed courses is not `numCourses`, return an empty array because a cycle prevents a complete ordering. Otherwise return the answer array.

**Intuition:** This is Course Schedule I with the actual topological ordering recorded. The same BFS both constructs the order and detects whether a cycle makes completion impossible.

**Tests**
```text
numCourses = 2, prerequisites = [[1,0]]
-> [0,1]

numCourses = 4, prerequisites = [[1,0],[2,0],[3,1],[3,2]]
-> [0,1,2,3] or [0,2,1,3]

numCourses = 1, prerequisites = []
-> [0]

numCourses = 2, prerequisites = [[1,0],[0,1]]
-> []
```
Multiple valid orders may exist. Validate an answer by checking that every prerequisite appears before its course.

**Complexity:** `O(V+E)` time and `O(V+E)` space including the adjacency list.

---

# Final Revision Checklist

Before coding a graph problem, ask:

1. What represents a node: a vertex, cell, city, or orange?
2. What are the edges/neighbours?
3. Is the graph directed or undirected?
4. Are diagonal moves allowed, or only four directions?
5. Is BFS suitable (levels, shortest unweighted distance, simultaneous spread) or DFS (components, paths, recursive exploration)?
6. Can the graph/grid be disconnected? If yes, do I need an outer loop?
7. When should I mark a node visited? Usually when enqueuing/pushing it or entering DFS.
8. What extra state is required?
   - Parent: undirected cycle detection.
   - `pathVisited`: directed cycle detection.
   - Colour: bipartite checking.
   - Distance: shortest path.
   - Component size: connected-region problems.
   - Indegree/finishing order: topological sorting.
9. What edge cases should I test: isolated node, disconnected graph, no sources, all-zero grid, cycle, no cycle, single-cell grid?
10. Can I explain the intuition before writing code?

---

# Progress Tracker

| # | Problem | Main pattern |
|---|---|---|
| 1 | Breadth First Search (BFS) | Queue |
| 2 | Depth First Search (DFS) | Recursion |
| 3 | Iterative DFS | Stack |
| 4 | Number of Provinces | Connected Components |
| 5 | Number of Islands (8 Directions) | Grid BFS |
| 6 | Flood Fill | BFS |
| 7 | Flood Fill | DFS |
| 8 | Rotten Oranges | Multi-Source BFS |
| 9 | Undirected Graph Cycle Detection | BFS + Parent |
| 10 | Bipartite Graph | BFS + Two-Colouring |
| 11 | Distance of Nearest 1 in Grid | Multi-Source BFS |
| 12 | Surrounded Regions | Boundary DFS |
| 13 | Number of Enclaves | Boundary DFS |
| 14 | Connected Cells in a Grid | DFS – 8 Directions |
| 15 | Is Graph Bipartite? (LeetCode 785) | BFS – Two-Colouring |
| 16 | Detect Cycle in a Directed Graph (GFG) | DFS + Path Visited |
| 17 | Find Eventual Safe States (LeetCode 802) | DFS + Cycle Detection |
| 18 | Find All Groups of Farmland (LeetCode 1992) | Iterative DFS |
| 19 | Topological Sort (GFG) | DFS + Stack |
| 20 | Topological Sort using BFS (Kahn's Algorithm) | BFS – Indegree & Queue |
| 21 | Detect Cycle in Directed Graph using BFS | BFS – Kahn's Algorithm |
| 22 | Course Schedule (LeetCode 207) | BFS – Kahn's Algorithm | 
| 23 | Course Schedule II (LeetCode 210) | BFS – Kahn's Algorithm |


**Current roadmap: 23 problems.**

## Next topic

The next recommended topic is **Topological Sort applications and variations**. The core BFS/DFS topological-sort patterns, directed-cycle detection, and Course Schedule I/II are now covered.
