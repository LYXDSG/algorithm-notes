package dp;

import java.util.Scanner;

// 数字三角形：自底向上动态规划解法
public class NumberTriangleDP {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // 1. 读取行数 N
        if (!sc.hasNextInt()) return;
        int n = sc.nextInt();

        // 2. 创建二维数组存储三角形数值（索引从 1 开始，方便对齐题目描述）
        int[][] a = new int[n + 1][n + 1];
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= i; j++) {
                a[i][j] = sc.nextInt();
            }
        }
        System.out.println(solveDP(n, a));
    }

    public static int solveDP(int n, int[][] a) {
        // dp[i][j] 存储从该点到底部的最大路径和
        int[][] dp = new int[n + 1][n + 1];

        // 1. 初始化边界：最后一行直接填入三角形的值
        for (int j = 1; j <= n; j++) {
            dp[n][j] = a[n][j];
        }

        // 2. 自底向上递推：从倒数第二行 (n-1) 开始算到第一行
        for (int i = n - 1; i >= 1; i--) {
            for (int j = 1; j <= i; j++) {
                dp[i][j] = a[i][j] + Math.max(dp[i + 1][j], dp[i + 1][j + 1]);
            }
        }

        // 3. 最终答案就在顶点
        return dp[1][1];
    }
}
