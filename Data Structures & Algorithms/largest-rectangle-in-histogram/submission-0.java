class Solution {
    public int largestRectangleArea(int[] heights) {
        Stack<int[]> indexes = new Stack<>();
        int max = 0;

        for (var i = 0; i < heights.length; ++i) {
            if (indexes.empty()) {
                max = Math.max(heights[i], max);
                indexes.push(new int[] {i, heights[i]});
                continue;
            }

            if (heights[i] >= indexes.peek()[1]) {
                indexes.push(new int[] {i, heights[i]});
            } else {
                var pop = new int[] {-1, -1};
                while(!indexes.empty() && heights[i] < indexes.peek()[1]) {
                    pop = indexes.pop();
                    var localMax = Math.max(heights[i], (i - pop[0]) * pop[1]);
                    max = Math.max(localMax, max);
                }
                indexes.push(new int[] {pop[0], heights[i]});
            }

        }

        while (!indexes.empty()) {
            var kop = indexes.pop();
            max = Math.max(max, (heights.length - kop[0]) * kop[1]);
        }

        return max;
    }
}