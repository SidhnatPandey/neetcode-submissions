class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer, Integer> mp = new HashMap<>();
        for (int p : nums) {
            mp.put(p, mp.getOrDefault(p, 0)+1);
        }
        PriorityQueue<int[]> pq = new PriorityQueue<>((int[] a, int[] b) -> b[1]-a[1]);
        for (int p : mp.keySet()) {
            pq.add(new int[]{p, mp.get(p)});
        }
        int ans[] = new int[k];
        int idx = 0;
        while (!pq.isEmpty() && idx < k) {
            ans[idx++] = pq.poll()[0];
        }
        return ans;
    }
}
