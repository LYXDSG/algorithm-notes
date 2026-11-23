package data_structure;

import java.util.Stack;

// Stack 栈基础 API 练习（LIFO: Last-In, First-Out）
public class StackDemo {
    public static void main(String[] args) {
        Stack<Integer> stack = new Stack<>();

        stack.push(10);
        stack.push(20);
        stack.push(30);
        System.out.println("栈: " + stack);

        int topElement = stack.peek();
        System.out.println("栈顶元素: " + topElement);

        int poppedElement = stack.pop();
        System.out.println("弹出的元素: " + poppedElement);

        System.out.println("栈是否为空: " + stack.isEmpty());
        System.out.println("栈大小: " + stack.size());
        System.out.println("最终栈: " + stack);
    }
}
