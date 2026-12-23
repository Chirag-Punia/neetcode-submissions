class TimeMap {
    class Pair{
        int timestamp;
        String value;
        Pair(int timestamp, String value){
            this.timestamp = timestamp;
            this.value = value;
        }
    }
    public Map<String, List<Pair>> mpp;
    public TimeMap() {
        mpp = new HashMap<>();
    }
    
    public void set(String key, String value, int timestamp) {
        List<Pair> temp = mpp.getOrDefault(key, new ArrayList<>());
        temp.add(new Pair(timestamp,value));
        mpp.put(key, temp);
    }
    
    public String get(String key, int timestamp) {
        List<Pair> p = mpp.get(key);
        if(p == null)return "";
        int l = 0;
        int r = p.size() - 1;
        while(l <= r){
            int mid = l + (r - l)/2;
            Pair curr = p.get(mid);
            if(curr.timestamp == timestamp)return curr.value;
            else if(curr.timestamp > timestamp)r = mid - 1;
            else l = mid + 1;
        }
        return r >= 0 ? p.get(r).value : "";

    }
}
