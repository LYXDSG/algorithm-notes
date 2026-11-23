package dp;

import java.util.Scanner;

// 斐波那契数列：动态规划解法（含 O(1) 滚动变量优化思路）
public class FibonacciDP {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        if (n <= 0) {
            System.out.println(0);
            return;
        }
        int[] dp = new int[n + 1];
        dp[0] = 0;
        dp[1] = 1;
        for (int i = 2; i <= n; i++) {
            dp[i] = dp[i - 1] + dp[i - 2];
        }
        System.out.println(dp[n]);
    }

    // 空间优化版 O(1)：只依赖前两个状态，用滚动变量即可存储
    public static int fibonacciRolling(int n) {
        if (n <= 0) return 0;
        if (n == 1) return 1;
        int prev2 = 0;
        int prev1 = 1;
        int curr = 0;
        for (int i = 2; i <= n; i++) {
            curr = prev1 + prev2;
            prev2 = prev1;
            prev1 = curr;
        }
        return curr;
    }
}
