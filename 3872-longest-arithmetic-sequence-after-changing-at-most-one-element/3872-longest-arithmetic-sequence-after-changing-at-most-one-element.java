class Solution {
    public int longestArithmetic(int[] nums) {
        int n = nums.length;

        int[] L = new int[n];
        int[] R = new int[n];

        L[0] = 1;
        L[1] = 2;
        for (int i = 2; i < n; i++) {
            L[i] = (nums[i] - nums[i - 1] == nums[i - 1] - nums[i - 2]) ? L[i - 1] + 1 : 2;
        }

        R[n - 1] = 1;
        R[n - 2] = 2;
        for (int i = n - 3; i >= 0; i--) {
            R[i] = (nums[i + 1] - nums[i] == nums[i + 2] - nums[i + 1]) ? R[i + 1] + 1 : 2;
        }

        int ans = 0;
        for (int i = 0; i < n; i++) {
            ans = Math.max(ans, L[i]);
        }

        for (int k = 0; k < n; k++) {
            int[] cands = new int[3];
            int cnt = 0;
            if (k - 2 >= 0) {
                cands[cnt++] = nums[k - 1] - nums[k - 2];
            }
            if (k + 2 <= n - 1) {
                cands[cnt++] = nums[k + 2] - nums[k + 1];
            }
            if (k - 1 >= 0 && k + 1 < n && (nums[k + 1] - nums[k - 1]) % 2 == 0) {
                cands[cnt++] = (nums[k + 1] - nums[k - 1]) / 2;
            }

            for (int c = 0; c < cnt; c++) {
                int D = cands[c];
                int a = leftLen(nums, L, k, D);
                int b = rightLen(nums, R, k, D);

                ans = Math.max(ans, a + 1);
                ans = Math.max(ans, b + 1);

                if (a > 0 && b > 0 && nums[k + 1] - nums[k - 1] == 2 * D) {
                    ans = Math.max(ans, a + 1 + b);
                }
            }
        }
        return ans;
    }

    private static int leftLen(int[] nums, int[] L, int k, int D) {
        int j = k - 1;
        if (j < 0) return 0;
        if (j == 0) return 1;
        return (nums[j] - nums[j - 1] == D) ? L[j] : 1;
    }

    private static int rightLen(int[] nums, int[] R, int k, int D) {
        int j = k + 1;
        int n = nums.length;
        if (j >= n) return 0;
        if (j == n - 1) return 1;
        return (nums[j + 1] - nums[j] == D) ? R[j] : 1;
    }
}
