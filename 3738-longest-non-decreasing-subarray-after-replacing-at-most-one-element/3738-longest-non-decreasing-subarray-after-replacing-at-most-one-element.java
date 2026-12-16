class Solution {
    public int longestSubarray(int[] nums) {
        int n = nums.length;
        if (n <= 2)
            return n;
        int[] l = new int[n], r = new int[n];
        l[0] = 1;
        r[n - 1] = 1;
        for (int i = 1; i < n; i++)
            l[i] = nums[i - 1] <= nums[i] ? l[i - 1] + 1 : 1;
        for (int i = n - 2; i >= 0; i--)
            r[i] = nums[i] <= nums[i + 1] ? r[i + 1] + 1 : 1;
        int best = 0;
        for (int i = 0; i < n; i++) {
            best = Math.max(best, l[i]);
            if (i > 0)
                best = Math.max(best, l[i - 1] + 1);
            if (i < n - 1)
                best = Math.max(best, r[i + 1] + 1);
            if (i > 0 && i < n - 1 && nums[i - 1] <= nums[i + 1])
                best = Math.max(best, l[i - 1] + r[i + 1] + 1);
        }
        return best;
    }
}