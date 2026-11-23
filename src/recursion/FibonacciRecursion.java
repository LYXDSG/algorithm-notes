package recursion;

import java.util.Scanner;

// 递归实现斐波那契数列（指数级时间复杂度对比参照）
public class FibonacciRecursion {
    public static int fibonacci(int n) {
        if (n < 2) {
            return n;
        }
        return fibonacci(n - 1) + fibonacci(n - 2);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        System.out.println(fibonacci(n));
    }
}
