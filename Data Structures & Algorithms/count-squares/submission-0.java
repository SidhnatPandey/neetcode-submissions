class CountSquares {

    class Point { 
        int x;
        int y;
        Point(int x, int y) {
            this.x = x;
            this.y = y;
        }
    }
    List<Point> list;
    Map<Integer, Integer> freqMap;

    public CountSquares() {
        list = new ArrayList<>();
        freqMap = new HashMap<>();
    }
    
    public void add(int[] point) {
        list.add(new Point(point[0], point[1]));
        int key = point[0] * 1001 + point[1];
        freqMap.put(key, freqMap.getOrDefault(key, 0) + 1);
    }
    
    public int count(int[] point) {
        int x1 = point[0];
        int y1 = point[1];
        int totalSquares = 0;

        for (Point p : list) {
            int x3 = p.x;
            int y3 = p.y;
            if (x1 == x3 || Math.abs(x1 - x3) != Math.abs(y1 - y3)) {
                continue;
            }
            int countCorner2 = freqMap.getOrDefault(x1 * 1001 + y3, 0);
            int countCorner4 = freqMap.getOrDefault(x3 * 1001 + y1, 0);

            totalSquares += countCorner2 * countCorner4;
        }

        return totalSquares;
    }
}