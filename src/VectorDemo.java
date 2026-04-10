import java.util.ArrayList;
import java.util.List;
import java.util.Vector;

public class VectorDemo {
    public static void main(String[] args) {

        // Default constructor (capacity = 10)
        Vector<Integer> v1 = new Vector<>();

        // Constructor with initial capacity
        Vector<Integer> v2 = new Vector<>(5);

        // Constructor with capacity + increment
        Vector<Integer> v3 = new Vector<>(5, 3);

        // Constructor using existing collection
        Vector<Integer> v4 = new Vector<>(v1);

        Vector<String> vector = new Vector<>();

// add() -> adds element at end
        vector.add("A");
        vector.add("B");
        vector.add("C");

// add(index, element) -> insert at position
        vector.add(1, "D");

// get(index) -> retrieve element
        System.out.println(vector.get(0));

// set(index, element) -> replace element
        vector.set(2, "X");

// remove(index) -> remove element at index
        vector.remove(1);

// remove(object) -> remove specific object
        vector.remove("A");

// size() -> number of elements
        System.out.println("Size: " + vector.size());

// capacity() -> current internal array capacity
        System.out.println("Capacity: " + vector.capacity());

// clear() -> remove all elements
        vector.clear();



        //THREAD SAFETY DEMONSTRATION
        // WITH ARRAYLIST
        List<Integer> list = new ArrayList<>();

        Runnable task = () -> {
            for(int i = 0; i < 1000; i++) {
                list.add(i);
            }
        };

        new Thread(task).start();
        new Thread(task).start();
        //Not thread safe so both the threads will add at the same time .
        // Final size may be less than 2000 ❌


        Vector<Integer> newVector = new Vector<>();

        Runnable demotask = () -> {
            for(int i = 0; i < 1000; i++) {
                newVector.add(i);
            }
        };

        new Thread(demotask).start();
        new Thread(demotask).start();
        //One thread will start adding , only after it is done the second one will start
        // Final size will be 2000 ✔
    }
}