# Graph Data Structure

## Problems Solved

| #   | Problem | Approach | Intuition |
|-----|---|---|---|
| 1   | Breadth First Search (BFS) | Queue | Explore nodes level by level. |
| 2   | Depth First Search (DFS) | Recursion | Explore as deep as possible before backtracking. |
| 3   | Iterative DFS | Stack | Use LIFO to simulate recursive DFS. |
| 4   | Number of Provinces | DFS | Count connected components in a graph. |
| 5   | Number of Islands (8 Directions) | BFS | Explore all 8 neighbouring cells to identify connected land. |
| 6   | Flood Fill | BFS | Replace the colour of all connected cells having the original colour. |
| 7   | Flood Fill | DFS | Recursively visit and recolour connected cells. |
| 8   | Rotten Oranges | Multi-Source BFS | Start from all rotten oranges simultaneously and track the minimum time to rot fresh oranges. |
| 9   | Undirected Graph Cycle Detection | BFS | Detect a visited neighbour that is not the current node's parent. |
| 10  | Bipartite Graph | BFS (Two-Coloring) | Assign two alternating colors to adjacent vertices; a same-color conflict means the graph is not bipartite. |
| 11  | Distance of Nearest 1 in Grid | Multi-Source BFS | Start BFS from all cells containing 1 simultaneously to calculate the minimum distance to every other cell. |
| 12  | Surrounded Regions | DFS | Start DFS from boundary O cells and preserve all connected O cells; convert the remaining O cells into X. |
| 13  | Number of Enclaves | Boundary DFS | Start DFS from boundary land cells to mark all land connected to the boundary. Count the remaining unvisited land cells as enclaves. |
| 14  | Connected Cells in a Grid | DFS – 8 Directions | Explore all eight neighbouring cells to calculate the size of each connected component and track the maximum region size. |
| 15  | Is Graph Bipartite? (LeetCode 785) | BFS – Two Colouring | Colour adjacent vertices with opposite colours. If two adjacent vertices have the same colour, the graph is not bipartite. |
| 16  | Detect Cycle in a Directed Graph (GFG) | DFS – Visited & Path Visited | If DFS encounters a node already present in the current recursion path, a directed cycle exists. |
| 17  | Find Eventual Safe States (LeetCode 802) | DFS – Cycle Detection | Use visited and pathVisited arrays to detect cycles. Nodes that do not lead to cycles are marked as safe. |
| 18  | Find All Groups of Farmland (LeetCode 1992) | Iterative DFS – Connected Components | Explore each farmland group and track its top-left and bottom-right coordinates. |
| 19 | Topological Sort (GFG) | DFS – Stack | Push each node after visiting all its neighbours; reverse finishing order gives the topological ordering. |