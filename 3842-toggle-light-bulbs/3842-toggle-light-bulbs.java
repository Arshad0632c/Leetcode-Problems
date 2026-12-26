class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        List<Integer> arr = new ArrayList<>();
        Map<Integer, Integer> mp = new HashMap<>();
        for (int i = 0; i < bulbs.size(); i++) {
            mp.put(bulbs.get(i), mp.getOrDefault(bulbs.get(i), 0) + 1);
        }
        for (int X : mp.keySet()) {
            if (mp.get(X) % 2 != 0) {
                arr.add(X);
            }
        }
        Collections.sort(arr);
        return arr;
    }
}