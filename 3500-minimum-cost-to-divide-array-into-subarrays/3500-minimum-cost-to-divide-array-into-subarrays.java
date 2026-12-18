import java.util.*;
import java.math.*;

class Solution {

    boolean bad(long m1, long b1, long m2, long b2, long m3, long b3) {
        return BigInteger.valueOf(b2 - b1)
                .multiply(BigInteger.valueOf(m2 - m3))
                .compareTo(
                    BigInteger.valueOf(b3 - b2)
                    .multiply(BigInteger.valueOf(m1 - m2))
                ) >= 0;
    }

    public long minimumCost(int[] nums, int[] cost, int k) {

        int n = nums.length;

        long[] A = new long[n + 1];
        long[] B = new long[n + 1];

        for (int r = 1; r <= n; r++) {
            A[r] = A[r - 1] + nums[r - 1];
            B[r] = B[r - 1] + cost[r - 1];
        }

        long INF = Long.MAX_VALUE / 4;

        long[] prev = new long[n + 1];
        Arrays.fill(prev, INF);
        prev[0] = 0;

        long ans = INF;

        long[] M = new long[n + 1];
        long[] C = new long[n + 1];

        for (int i = 1; i <= n; i++) {

            long[] cur = new long[n + 1];
            Arrays.fill(cur, INF);

            int head = 0, tail = 0;

            for (int r = 1; r <= n; r++) {

                int j = r - 1;

                if (prev[j] < INF) {

                    long m = -B[j];
                    long b = prev[j];

                    while (tail - head >= 2 &&
                           bad(M[tail - 2], C[tail - 2],
                               M[tail - 1], C[tail - 1],
                               m, b)) {
                        tail--;
                    }

                    M[tail] = m;
                    C[tail] = b;
                    tail++;
                }

                if (tail == head) continue;

                long x = A[r] + (long) k * i;

                while (tail - head >= 2 &&
                       M[head + 1] * x + C[head + 1]
                       <= M[head] * x + C[head]) {
                    head++;
                }

                cur[r] = M[head] * x + C[head] + B[r] * x;
            }

            ans = Math.min(ans, cur[n]);
            prev = cur;
        }

        return ans;
    }
}