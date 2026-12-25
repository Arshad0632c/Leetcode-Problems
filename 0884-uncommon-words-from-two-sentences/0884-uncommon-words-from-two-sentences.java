class Solution {
    public String[] uncommonFromSentences(String s1, String s2) {
        Map<String, Integer> mp = new HashMap<>();
        String s3[] = s1.split(" ");
        String s4[] = s2.split(" ");
        for (int i = 0; i < s3.length; i++) {
            mp.put(s3[i], mp.getOrDefault(s3[i], 0) + 1);
        }
        for (int i = 0; i < s4.length; i++) {
            mp.put(s4[i], mp.getOrDefault(s4[i], 0) + 1);
        }
        String arr[] = new String[100];
        int index = 0;
        for (String x : mp.keySet()) {
            if (mp.get(x) == 1) {
                arr[index] = x;
                index++;
            }
        }
        return Arrays.copyOf(arr, index);
    }
}