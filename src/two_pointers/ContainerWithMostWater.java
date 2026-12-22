package two_pointers;
/*LC 11
* 给定一个长度为 n 的整数数组 height 。
* 有 n 条垂线，第 i 条线的两个端点是 (i, 0) 和 (i, height[i]) 。

找出其中的两条线，使得它们与 x 轴共同构成的容器可以容纳最多的水。

返回容器可以储存的最大水量。

说明：你不能倾斜容器。



示例 1：



输入：[1,8,6,2,5,4,8,3,7]
输出：49
解释：图中垂直线代表输入数组 [1,8,6,2,5,4,8,3,7]。
在此情况下，容器能够容纳水（表示为蓝色部分）的最大值为 49。
示例 2：

输入：height = [1,1]
输出：1*/
public class ContainerWithMostWater {
    public int containerWithMostWater(int[] height){
        int R = height.length-1;
        int maxArea = 0;
        int L =0;
//        while(L<R){
//            int result = (R-L)*Math.min(height[L], height[R]);
//            if(maxArea<result) maxArea=result;
//            while(height[L]> height[R]){
//                R--;
//                result=(R-L)*Math.min(height[L], height[R]);
//                if(maxArea<result) maxArea=result;
//            }
//            L++;
//        }
        //bug:这种写法虽然算对，但是比较危险，
        //因为内层循环R--不受外层L<R约束，会减到和L相等
        //还会多算一次，如果写成内层条件写成height[L]>= height[R]
        //也符合直觉，但是R会减小到甚至可能为-1.然后报数组越界的错
        while(L<R){
            //1.算一次当前面积
            int area = (R-L)*Math.min(height[R],height[L]);
            maxArea=Math.max(maxArea,area);
            if(height[L]<height[R]){
                L++;
            }else{
                R--;
            }
        }
        return maxArea;
    }

    public static void main(String[] args){
        ContainerWithMostWater cw = new ContainerWithMostWater();
        int[] height={1,2,6,4,7,6,3,6,9,};
        int[] height01={1,1};
        int[] height02 ={1, 8, 6, 2, 5, 4, 8, 3, 7};
        System.out.println(cw.containerWithMostWater(height02));
    }
}
