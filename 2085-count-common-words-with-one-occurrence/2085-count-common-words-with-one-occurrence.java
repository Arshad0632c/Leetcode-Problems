class Solution {
    public int countWords(String[] words1, String[] words2) {
        int count = 0;
        Map<String, Integer> mp1 = new HashMap<>();
        Map<String, Integer> mp2 = new HashMap<>();
        for (int i = 0; i < words1.length; i++) {
            mp1.put(words1[i], mp1.getOrDefault(words1[i], 0) + 1);
        }
        for (int i = 0; i < words2.length; i++) {
            mp2.put(words2[i], mp2.getOrDefault(words2[i], 0) + 1);
        }
        for (String X : mp1.keySet()) {
            if (mp1.get(X) == 1 && mp2.containsKey(X) && mp2.get(X) == 1) {
                count++;
            }
        }
        return count;

    }
}