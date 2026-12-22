class Solution {
    public int minimumCost(int[] nums) {
        int sum = 0;
        int n = nums.length;
        sum += nums[0];
        int arr[] = new int[n - 1];
        for (int i = 1; i < n; i++) {
            arr[i - 1] = nums[i];
        }
        Arrays.sort(arr);
        for (int i = 0; i < 2; i++) {
            sum += arr[i];
        }
        return sum;

    }
}