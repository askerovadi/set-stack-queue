import java.util.*;

public class part2 {

    public static void main(String[] args) {

        // 1. Basic Offer / Peek / Poll (Queue)
        System.out.println("1. Offer / Peek / Poll:");
        ArrayDeque<Integer> queue = new ArrayDeque<>();
        queue.offer(10);
        queue.offer(20);
        queue.offer(30);

        System.out.println("Peek: " + queue.peek());
        while (!queue.isEmpty()) {
            System.out.println("Poll: " + queue.poll());
        }
        System.out.println();

        // 2. Stack Behavior (push / pop)
        System.out.println("2. Stack Behavior:");
        ArrayDeque<String> stack = new ArrayDeque<>();
        stack.push("A");
        stack.push("B");
        stack.push("C");

        while (!stack.isEmpty()) {
            System.out.println("Pop: " + stack.pop());
        }
        System.out.println();

        // 3. Add First / Last
        System.out.println("3. Add First / Last:");
        ArrayDeque<Integer> deque1 = new ArrayDeque<>();
        deque1.addFirst(2);
        deque1.addFirst(1);
        deque1.addLast(3);
        deque1.addLast(4);

        for (int x : deque1) {
            System.out.print(x + " ");
        }
        System.out.println("\n");

        // 4. Offer First / Last return value
        System.out.println("4. Offer First / Last:");
        ArrayDeque<Integer> deque2 = new ArrayDeque<>();
        System.out.println(deque2.offerFirst(10));
        System.out.println(deque2.offerLast(20));
        System.out.println(deque2);
        System.out.println();

        // 5. Peek Variants
        System.out.println("5. Peek Variants:");
        ArrayDeque<Integer> deque3 = new ArrayDeque<>();
        deque3.add(1);
        deque3.add(2);
        deque3.add(3);

        System.out.println(deque3.peek());
        System.out.println(deque3.peekFirst());
        System.out.println(deque3.peekLast());

        deque3.clear();
        System.out.println(deque3.peek());
        System.out.println();

        // 6. Poll Variants
        System.out.println("6. Poll Variants:");
        ArrayDeque<Integer> deque4 = new ArrayDeque<>();
        deque4.add(1);
        deque4.add(2);
        deque4.add(3);

        while (!deque4.isEmpty()) {
            System.out.println("Poll: " + deque4.pollFirst());
        }
        System.out.println();

        // 7. Remove First / Last Occurrence
        System.out.println("7. Remove First / Last Occurrence:");
        ArrayDeque<String> deque5 = new ArrayDeque<>();
        deque5.add("a");
        deque5.add("b");
        deque5.add("c");
        deque5.add("b");
        deque5.add("a");

        deque5.removeFirstOccurrence("b");
        System.out.println(deque5);

        deque5.removeLastOccurrence("a");
        System.out.println(deque5);
        System.out.println();

        // 8. IsEmpty & Size
        System.out.println("8. IsEmpty & Size:");
        ArrayDeque<Integer> deque6 = new ArrayDeque<>();
        System.out.println(deque6.size() + " " + deque6.isEmpty());
        deque6.add(5);
        System.out.println(deque6.size() + " " + deque6.isEmpty());
        deque6.remove();
        System.out.println(deque6.size() + " " + deque6.isEmpty());
        System.out.println();

        // 9. Clear Deque
        System.out.println("9. Clear Deque:");
        ArrayDeque<Integer> deque7 = new ArrayDeque<>();
        deque7.add(1);
        deque7.add(2);
        deque7.clear();
        System.out.println(deque7.peek());
        System.out.println(deque7.isEmpty());
        System.out.println();

        // 10. Palindrome Check
        System.out.println("10. Palindrome Check:");
        String word = "level";
        System.out.println(word + " -> " + isPalindrome(word));
        System.out.println();

        // 11. Task Scheduler
        System.out.println("11. Task Scheduler:");
        TaskScheduler scheduler = new TaskScheduler();
        scheduler.addTask("Low priority task", false);
        scheduler.addTask("High priority task", true);
        scheduler.addTask("Normal task", false);
        scheduler.processTask();
        scheduler.processTask();
        scheduler.processTask();
    }

    // Palindrome method
    public static boolean isPalindrome(String text) {
        ArrayDeque<Character> deque = new ArrayDeque<>();
        for (char c : text.toCharArray()) {
            deque.addLast(c);
        }

        while (deque.size() > 1) {
            if (!deque.pollFirst().equals(deque.pollLast())) {
                return false;
            }
        }
        return true;
    }
}

// Task Scheduler class
class TaskScheduler {
    private ArrayDeque<String> tasks = new ArrayDeque<>();

    public void addTask(String task, boolean highPriority) {
        if (highPriority) {
            tasks.addFirst(task);
        } else {
            tasks.addLast(task);
        }
    }

    public void processTask() {
        if (tasks.isEmpty()) {
            System.out.println("No tasks to process");
        } else {
            System.out.println("Processing: " + tasks.pollFirst());
        }
    }
}