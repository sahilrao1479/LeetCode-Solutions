
class Solution {
    public int minimumAverageDifference(int[] nums) {
        long total = 0, sum = 0;
        int ans = 0;
        long min = Long.MAX_VALUE;

        for (int x : nums) total += x;

        for (int i = 0; i < nums.length; i++) {
            sum += nums[i];

            long left = sum / (i + 1);
            long right = (i == nums.length - 1) ? 0 :
                         (total - sum) / (nums.length - i - 1);

            long diff = Math.abs(left - right);

            if (diff < min) {
                min = diff;
                ans = i;
            }
        }

        return ans;
    }
}
