class MedianFinder {

    PriorityQueue<Integer> leftHeap, rightHeap;
    public MedianFinder() {
        leftHeap = new PriorityQueue<>(Collections.reverseOrder());
        rightHeap = new PriorityQueue<>();
    }
    
    public void addNum(int num) {
        leftHeap.add(num);
        rightHeap.add(leftHeap.poll());
        if (leftHeap.size() < rightHeap.size()) {
            leftHeap.add(rightHeap.poll());
        }
    }
    
    public double findMedian() {
        if (leftHeap.size() > rightHeap.size()) {
            return leftHeap.peek();
        }
        return (leftHeap.peek() + rightHeap.peek()) / 2.0;
    }
}
