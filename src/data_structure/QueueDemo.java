package data_structure;

import java.util.LinkedList;
import java.util.Queue;

// Queue 队列基础 API 练习（FIFO: First-In, First-Out）
public class QueueDemo {
    public static void main(String[] args) {
        Queue<Integer> queue = new LinkedList<>();

        queue.offer(10);
        queue.offer(20);
        queue.offer(30);
        System.out.println("队列: " + queue);

        int frontElement = queue.peek();
        System.out.println("队头元素: " + frontElement);

        int dequeuedElement = queue.poll();
        System.out.println("出队的元素: " + dequeuedElement);

        System.out.println("队列是否为空: " + queue.isEmpty());
        System.out.println("队列大小: " + queue.size());
        System.out.println("最终队列: " + queue);
    }
}
