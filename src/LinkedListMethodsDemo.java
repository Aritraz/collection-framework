import java.util.LinkedList;
import java.util.Queue;
import java.util.Deque;

public class LinkedListMethodsDemo {

    public static void main(String[] args) {

        // ============================
        // Creating a LinkedList
        // ============================
        LinkedList<Integer> list = new LinkedList<>();

        // add() -> adds element at the end
        list.add(10);
        list.add(20);
        list.add(30);

        // addFirst() -> adds element at the beginning
        list.addFirst(5);

        // addLast() -> adds element at the end
        list.addLast(40);

        // add(index, element) -> inserts element at given index
        list.add(2, 15);

        System.out.println("List after additions: " + list);


        // ============================
        // Accessing Elements
        // ============================

        // get(index) -> returns element at given index
        System.out.println("Element at index 2: " + list.get(2));

        // getFirst() -> returns first element
        System.out.println("First element: " + list.getFirst());

        // getLast() -> returns last element
        System.out.println("Last element: " + list.getLast());


        // ============================
        // Removing Elements
        // ============================

        // remove() -> removes first element
        list.remove();

        // remove(index) -> removes element at index
        list.remove(2);

        // removeFirst() -> removes first element
        list.removeFirst();

        // removeLast() -> removes last element
        list.removeLast();

        System.out.println("List after removals: " + list);


        // ============================
        // Checking Elements
        // ============================

        // contains() -> checks if element exists
        System.out.println("Contains 20? " + list.contains(20));

        // size() -> number of elements in list
        System.out.println("Size of list: " + list.size());


        // ============================
        // Iteration
        // ============================

        // for-each loop
        for (Integer num : list) {
            System.out.println(num);
        }


        // ============================
        // removeIf() -> remove elements based on condition
        // ============================

        list.add(10);
        list.add(15);
        list.add(20);

        // remove all even numbers
        list.removeIf(n -> n % 2 == 0);

        System.out.println("After removeIf: " + list);


        // ============================
        // Using LinkedList as Queue
        // ============================

        Queue<Integer> queue = new LinkedList<>();

        // offer() -> adds element to queue
        queue.offer(100);
        queue.offer(200);

        // poll() -> removes and returns head
        System.out.println("Poll: " + queue.poll());

        // peek() -> returns head without removing
        System.out.println("Peek: " + queue.peek());


        // ============================
        // Using LinkedList as Deque
        // ============================

        Deque<Integer> deque = new LinkedList<>();

        // addFirst() -> add element at front
        deque.addFirst(1);

        // addLast() -> add element at end
        deque.addLast(2);

        // removeFirst() -> remove from front
        deque.removeFirst();

        // removeLast() -> remove from end
        deque.removeLast();


        // ============================
        // Clearing the List
        // ============================

        // clear() -> removes all elements
        list.clear();

        System.out.println("List after clear: " + list);
    }
}