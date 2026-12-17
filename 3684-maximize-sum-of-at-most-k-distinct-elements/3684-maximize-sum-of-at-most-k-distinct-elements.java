class Solution {
    public int[] maxKDistinct(int[] nums, int k) {
       Arrays.sort(nums);
       Set<Integer> s = new HashSet<>();
       for(int i = 0; i < nums.length; i++) {
            s.add(nums[i]);
       }
       ArrayList<Integer> arr = new ArrayList<>(s);
       Collections.sort(arr,Collections.reverseOrder());
       int size = Math.min(arr.size(),k);
       int res[] = new int[size];
       for (int i = 0; i < size; i++){
            res[i] = arr.get(i);
       }
       return res;
       

    }
}