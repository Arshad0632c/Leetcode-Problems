class Solution {
    public int findMirrorException(int[] nums) {
        Set<Integer> s = new HashSet<>();
        for (int i = 0; i < nums.length; i++) {
            s.add(nums[i]);
        }
        for (int x : s) {
             int org = x;
             int rev = 0;
             while(org != 0) {
                rev = rev * 10 + (org % 10);
                org /= 10;
             }
             if(!s.contains(rev)) {
                return x;
             }
        }
        return -1;
         
    }
}