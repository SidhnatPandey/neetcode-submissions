class TimeMap {
    class Pair{
        int timestamp;
        String value;

        Pair(int timestamp,String value){
            this.timestamp = timestamp;
            this.value = value;
        }
    }

    Map<String, List<Pair>> map;
    public TimeMap() {
        map = new HashMap<>();
    }
    
    public void set(String key, String value, int timestamp) {
        List<Pair> list = map.get(key);
        if (list == null) {
            list = new ArrayList<>();
            list.add(new Pair(timestamp, value));
            map.put(key, list);
        } else {
            map.get(key).add(new Pair(timestamp, value));
        }
    }
    
    public String get(String key, int timestamp) {
        List<Pair> list = map.get(key);
        int l = 0, r = list == null ? -1 : list.size()-1;
        while (l <= r) {
            int mid = l + (r-l)/2;
            if (list.get(mid).timestamp < timestamp) {
                l = mid + 1;
            } else if (list.get(mid).timestamp > timestamp) {
                r = mid - 1;
            } else {
                return list.get(mid).value;
            }
        }
        if (r >= 0) {
            return list.get(r).value;
        }
        return "";
    }
}
