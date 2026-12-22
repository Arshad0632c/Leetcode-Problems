class Solution {
    public boolean isPalindrome(String s) {
        String a = s.replaceAll("[^a-zA-Z0-9]", "");
        String b = a.toLowerCase();
        int left = 0;
        int right = b.length() - 1;
        while (left < right) {
            if (b.charAt(left) == b.charAt(right)) {
                left++;
                right--;
            } else {
                return false;
            }
        }
        return true;
    }
}