class Solution {
    public int sumOfEncryptedInt(int[] nums) {
        int sum = 0;
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] > 9) {
                int digit = 0;
                int count = 0;
                int Max = 0;
                while (nums[i] != 0) {
                    digit = nums[i] % 10;
                    Max = Math.max(Max, digit);
                    count++;
                    nums[i] /= 10;

                }
                String res = "";
                for (int j = 0; j < count; j++) {
                    res += Max;
                }
                int num = Integer.parseInt(res);
                sum += num;

            } else {
                sum += nums[i];
            }
        }
        return sum;
    }
}