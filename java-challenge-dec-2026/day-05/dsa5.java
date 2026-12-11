/* 
Largest Island Area
Medium
Graph
DFS
BFS
Simulation
You are given an m x n binary matrix grid. An island is a group of 1s (representing land) connected 4-directionally (horizontal or vertical). You may assume all four edges of the grid are surrounded by water.

The area of an island is the number of cells with a value 1 in the island.

Return the maximum area of an island in the grid. If there is no island, return 0.

Example 1:


Input:
grid = [
    [0,0,1,0,0,0,0,1,0,0,0,0,0],
    [0,0,0,0,0,0,0,1,1,1,0,0,0],
    [0,1,1,0,1,0,0,0,0,0,0,0,0],
    [0,1,0,0,1,1,0,0,1,0,1,0,0],
    [0,1,0,0,1,1,0,0,1,1,1,0,0],
    [0,0,0,0,0,0,0,0,0,0,1,0,0],
    [0,0,0,0,0,0,0,1,1,1,0,0,0],
    [0,0,0,0,0,0,0,1,1,0,0,0,0]
]

Output: 6
Explanation: The answer is not 11, because the island must be connected 4-directionally.

Example 2:
Input:
grid = [
    [0,0,0,0,0,0,0,0]
]

Output: 0
Constraints

The grid will have dimensions m x n where (1 <= m, n <= 50).
Each cell in the grid will be either 0 (water) or 1 (land).
*/

class Solution {
    public int maxAreaOfIsland(int[][] grid) {
        int max = 0;
        for (int r = 0; r < grid.length; r++) {
            for (int c = 0; c < grid[0].length; c++) {
                max = Math.max(max, dfs(grid, r, c));
            }
        }
        return max;
    }

    private int dfs(int[][] grid, int r, int c) {
        // stop if outside the grid or on water
        if (r < 0 || r >= grid.length || c < 0 || c >= grid[0].length
                || grid[r][c] == 0) {
            return 0;
        }

        grid[r][c] = 0; // mark as visited

        return 1
                + dfs(grid, r + 1, c)
                + dfs(grid, r - 1, c)
                + dfs(grid, r, c + 1)
                + dfs(grid, r, c - 1);
    }
}