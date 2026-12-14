class Solution {
    public int lastStoneWeight(int[] stones) {
        if (stones.length == 1) return stones[0];
        PriorityQueue<Integer> pq = new PriorityQueue<>(Collections.reverseOrder());
        for (int p : stones) {
            pq.add(p);
        }
        while (pq.size() > 1) {
            int x = pq.poll(), y = pq.poll();
            if (x != y) {
                pq.add(Math.abs(x-y));
            }
        }
        return pq.isEmpty() ? 0 : pq.peek();
    }
}
