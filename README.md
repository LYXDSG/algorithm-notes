# algorithm-notes

Java 算法与数据结构刷题笔记，按专题分类整理，持续记录经典题解与校招 / 暑期实习高频题（LeetCode Hot 100）。

## 目录结构与已收录题解

| 专题目录 | 文件 | 题目 / 内容 | 核心思路与复杂度 |
|---|---|---|---|
| `src/dp/` | `ZeroOneKnapsack.java` | 0-1 背包（蓝桥 19681） | 二维 DP（Dynamic Programming 动态规划），时间 `O(N·M)`，空间 `O(N·M)` |
| `src/dp/` | `NumberTriangleDP.java` | 数字三角形（自底向上 DP） | 状态转移 `dp[i][j] = a[i][j] + max(dp[i+1][j], dp[i+1][j+1])`，时间 `O(N²)` |
| `src/dp/` | `FibonacciDP.java` | 斐波那契数列（DP + 滚动变量） | 线性递推 `O(N)`，附 `O(1)` 空间滚动变量实现 |
| `src/dp/` | `ClimbLadder.java` | LeetCode 70 · 爬楼梯（Hot 100） | 一维线性 DP（`dp[i] = dp[i-1] + dp[i-2]` + 小值提前短路），时间 `O(N)` |
| `src/dp/` | `MinCostClimbingStairs.java` | LeetCode 746 · 使用最小花费爬楼梯 | 一维 DP（`dp` 开 `n+1`，`dp[i]=min(dp[i-1]+cost[i-1], dp[i-2]+cost[i-2])`），时间 `O(N)` |
| `src/dp/` | `HouseRobber.java` | LeetCode 198 · 打家劫舍（Hot 100） | 一维决策 DP（偷与不偷 `max(dp[i-1], dp[i-2]+nums[i])` + 单元素边界），时间 `O(N)` |
| `src/dp/` | `DeleteAndEarn.java` | LeetCode 740 · 删除并获得点数 | 值域桶聚合总点数 `points[x] += x` 后归约成打家劫舍一维 DP，时间 `O(N + M)` |
| `src/array_hash/` | `GroupAnagrams.java` | LeetCode 49 · 字母异位词分组（Hot 100） | 排序归一化指纹做 `HashMap` Key（`new String(char[])`），时间 `O(N·K log K)` |
| `src/two_pointers/` | `MoveZeroes.java` | LeetCode 283 · 移动零（Hot 100） | 快慢双指针原地交换（同向不回头维持循环不变量），时间 `O(N)`，空间 `O(1)` |
| `src/two_pointers/` | `ContainerWithMostWater.java` | LeetCode 11 · 盛最多水的容器（Hot 100） | 对撞双指针单调剪枝（单层 `while(L<R)` + `if/else` 挪短板），时间 `O(N)`，空间 `O(1)` |
| `src/recursion/` | `NumberTriangleMemo.java` | 数字三角形（记忆化搜索） | DFS（Depth-First Search）+ `memo` 数组剪枝去重，时间 `O(N²)` |
| `src/recursion/` | `FibonacciRecursion.java` | 斐波那契数列（朴素递归） | 递归基线对照版，时间 `O(2ⁿ)` |
| `src/tree/` | `BinaryTreeTraversal.java` | 二叉树层序建树与前/中/后序遍历 | BFS（Breadth-First Search）队列建树 + DFS 三序递归遍历，时间 `O(N)` |
| `src/sort/` | `BubbleSort.java` | 冒泡排序过程演示 | 相邻比较交换，时间 `O(N²)`，空间 `O(1)` |
| `src/data_structure/` | `QueueDemo.java` | Queue 队列基础 API | FIFO（First-In, First-Out 先进先出）`offer / peek / poll` 练习 |
| `src/data_structure/` | `StackDemo.java` | Stack 栈基础 API | LIFO（Last-In, First-Out 后进先出）`push / peek / pop` 练习 |

## 后续刷题专题规划（Hot 100 进阶）

- [ ] `array_hash`：两数之和、~~字母异位词分组~~ ✅、最长连续序列
- [ ] `two_pointers`：~~移动零~~ ✅、~~盛最多水的容器~~ ✅、三数之和
- [ ] `linked_list`：反转链表、环形链表、合并有序链表、LRU 缓存
- [ ] `binary_search`：二分查找、搜索旋转排序数组
- [ ] `backtracking`：全排列、子集、组合总和
- [ ] `dp`：~~爬楼梯~~ ✅、~~最小花费爬楼梯~~ ✅、~~打家劫舍~~ ✅、~~删除并获得点数~~ ✅、零钱兑换、最长递增子序列

## 本地编译运行

```bash
javac -encoding UTF-8 -d out src/dp/ZeroOneKnapsack.java
java -cp out dp.ZeroOneKnapsack
```
