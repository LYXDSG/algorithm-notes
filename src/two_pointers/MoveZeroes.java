package two_pointers;

import java.util.Arrays;

/**LC 283
 *给定一个数组 nums，编写一个函数将所有 0 移动到数组的末尾，
 * 同时保持非零元素的相对顺序。
 *
 * 请注意 ，必须在不复制数组的情况下原地对数组进行操作。
 * 示例 1:
 *
 * 输入: nums = [0,1,0,3,12]
 * 输出: [1,3,12,0,0]
 * 示例 2:
 *
 * 输入: nums = [0]
 * 输出: [0]
 *
 *
 * 提示:
 *
 * 1 <= nums.length <= 104
 * -231 <= nums[i] <= 231 - 1
 */

public class MoveZeroes {
    public void moveZeroes(int[] nums){
        int slow = 0;
        for(int fast =0; fast<nums.length; fast++){
//            if(nums[fast]!=0&&slow!=fast){
//                swap(nums,slow,fast);
//                slow++;
//            }
            //bug1:判断条件要分级，只要nums[fast]!=0,就一定要slow++
            if(nums[fast]!=0){
                if(slow!=fast){
                    swap(nums,slow,fast);
                }
                slow++;
            }
        }
    }
    //交换slow和fast的值
    public void swap(int[]nums,int num1,int num2){
        int tmp = nums[num1];
        nums[num1] = nums[num2];
        nums[num2] = tmp;
    }
    public static void main(String[] args){
        MoveZeroes mz = new MoveZeroes();
        int[] nums = {1,3,4,0,0,0,5,0,3};
        mz.moveZeroes(nums);
//        System.out.println(nums);
        //bug2:int数组不能直接sout，不然会自动触发nums.toString()导致乱码
        System.out.println(Arrays.toString(nums));
    }
}
