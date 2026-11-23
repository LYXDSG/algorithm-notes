package sort;

// 冒泡排序过程演示
public class BubbleSort {
    public static void bubbleSort(int[] nums) {
        int size = nums.length;
        for (int i = 0; i < size; i++) {
            System.out.println("第" + (i + 1) + "轮交换开始");
            for (int j = 0; j < size - 1 - i; j++) {
                if (nums[j] > nums[j + 1]) {
                    int temp = nums[j];
                    nums[j] = nums[j + 1];
                    nums[j + 1] = temp;
                }
                printArray(nums);
            }
        }
    }

    public static void printArray(int[] nums) {
        for (int num : nums) {
            System.out.print(num + " ");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        int[] nums = new int[]{98, 90, 34, 56, 21};
        printArray(nums);
        bubbleSort(nums);
    }
}
