package dp;

import java.util.Scanner;

/**
 * LeetCode 746 · 使用最小花费爬楼梯（Min Cost Climbing Stairs · Easy）
 *
 * 给你一个整数数组 cost，其中 cost[i] 是从楼梯第 i 个台阶向上爬需要支付的费用。
 * 一旦你支付此费用，即可选择向上爬 1 个 或者 2 个 台阶。
 *
 * 你可以选择从下标为 0 或下标为 1 的台阶免费开始爬楼梯；
 * 请你计算并返回达到楼梯顶部（即下标 n = cost.length，越过最后一个台阶！）的最低花费。
 */
public class MinCostClimbingStairs {
    public int minCostClimbingStairs(int[] cost){
        int n = cost.length;
        int dp[] = new int[n+1];
        dp[0]=0;
        dp[1]=0;
        for(int i = 2; i<=n ;i++){
            dp[i]=Math.min(dp[i-1]+cost[i-1],dp[i-2]+cost[i-2]);
        }
        return dp[n];
    }


    public static void main(String[] args){
        int[] cost1 = {1,2,2,3,2,5,3,6,9,7};
        MinCostClimbingStairs sol = new MinCostClimbingStairs();
        System.out.println(sol.minCostClimbingStairs(cost1));
    }

}
