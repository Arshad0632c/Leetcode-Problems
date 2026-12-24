class Solution {
    public int firstUniqChar(String s) {
        Map<Character, Integer> mp = new HashMap<>();
        char ch[] = s.toCharArray();
        for (int i = 0; i < ch.length; i++) {
            mp.put(ch[i], mp.getOrDefault(ch[i], 0) + 1);
        }
        for (int i = 0; i < ch.length; i++) {
            if (mp.get(ch[i]) == 1) {
                return i;
            }
        }
        return -1;
    }
}