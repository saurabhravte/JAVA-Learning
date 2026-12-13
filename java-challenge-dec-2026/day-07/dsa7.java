/*
Max Area in Histogram
*/

class Solution {
    public int maxAreaInHistogram(int[] heights) {
        int n = heights.length;
        int[] stack = new int[n + 1];
        int top = -1;
        long best = 0;

        for (int i = 0; i <= n; i++) {
            int cur = (i == n) ? 0 : heights[i];

            while (top >= 0 && heights[stack[top]] >= cur) {
                int h = heights[stack[top--]];
                int left = (top == -1) ? -1 : stack[top];
                int width = i - left - 1;
                best = Math.max(best, (long) h * width);
            }
            stack[++top] = i; // push the index i, not 1
        }
        return (int) best;
    }
}