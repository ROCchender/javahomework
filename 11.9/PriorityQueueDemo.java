import java.util.PriorityQueue;
import java.util.Queue;

public class PriorityQueueDemo {
    public static void main(String[] args) {
        System.out.println("=== 11.9 PriorityQueue 优先级队列演示 ===");

        Queue<Integer> priorityQueue = new PriorityQueue<>();

        int[] array = {1, 5, 3, 7, 6, 9, 8};
        
        System.out.println("原始数组：");
        for (int num : array) {
            System.out.print(num + " ");
        }
        System.out.println();

        System.out.println("\n将数组元素插入PriorityQueue：");
        for (int num : array) {
            priorityQueue.offer(num);
            System.out.println("插入元素 " + num + " 后，队列内容：" + priorityQueue);
        }

        System.out.println("\nPriorityQueue的完整内容：");
        System.out.println(priorityQueue);

        System.out.println("\n从PriorityQueue中取出元素（按优先级顺序）：");
        while (!priorityQueue.isEmpty()) {
            int element = priorityQueue.poll();
            System.out.println("取出元素：" + element + "，剩余队列：" + priorityQueue);
        }
        
        System.out.println("\n=== 结论 ===");
        System.out.println("PriorityQueue默认按照自然顺序（升序）对元素进行排序。");
        System.out.println("当插入{1, 5, 3, 7, 6, 9, 8}时，元素会被自动排序为{1, 3, 5, 7, 6, 9, 8}。");
        System.out.println("在取出元素时，总是先取出最小的元素，这体现了优先级队列的特性。");
    }
}