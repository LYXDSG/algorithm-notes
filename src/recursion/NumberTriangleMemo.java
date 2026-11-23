package recursion;

import java.util.Arrays;
import java.util.Scanner;

// 数字三角形：记忆化搜索（递归 + memo 数组去重）
public class NumberTriangleMemo {
    static int n;
    static int[][] triangle;
    static int[][] memo;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // 1. 读取行数
        if (!sc.hasNextInt()) return;
        n = sc.nextInt();

        triangle = new int[n + 1][n + 1];
        memo = new int[n + 1][n + 1];

        // 2. 读取三角形数据并初始化记忆化数组为 -1
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= i; j++) {
                triangle[i][j] = sc.nextInt();
            }
            Arrays.fill(memo[i], -1);
        }

        // 3. 从顶点 (1, 1) 开始递归计算
        System.out.println(solve(1, 1));
    }

    /**
     * 计算从 (row, col) 出发到底部的最大路径和
     */
    public static int solve(int row, int col) {
        if (row == n) {
            return triangle[row][col];
        }
        if (memo[row][col] != -1) {
            return memo[row][col];
        }
        int leftPath = solve(row + 1, col);
        int rightPath = solve(row + 1, col + 1);
        int result = triangle[row][col] + Math.max(leftPath, rightPath);
        memo[row][col] = result;
        return result;
    }
}
