import java.util.*;

public class MyArrayList {

    public static void main(String[] args) {
//        ArrayList<Integer> list = new ArrayList<>();
//        list.add(10); list.add(20); list.add(30); list.add(11);

        //list.remove(Integer.valueOf(20));
      //  list.remove(10); //Treat this as index not value

    //    List<Integer> list2 =  List.of(10,20,20,30,34); // Returns an unmodifiable list containing five elements. //Cant add or replace or delete
//        list2.add(10); // java.lang.UnsupportedOperationException
//        list2.add(2,44); //java.lang.UnsupportedOperationException
  //     list2.remove(2); //java.lang.UnsupportedOperationException

      //  List<Integer> list3 = Arrays.asList(10,20); // Returns a fixed-size list backed by the specified array. . Cant add
       // list3.add(20); //java.lang.UnsupportedOperationException
       // list3.remove(Integer.valueOf(10)); //java.lang.UnsupportedOperationException
       // list3.add(1,10); ////java.lang.UnsupportedOperationException



        // Q11. Remove even numbers safely (avoid ConcurrentModificationException)
        // Input: [1,2,3,4,5,6]
        // Output: [1,3,5]

//        List<Integer> numbers = new ArrayList<>();
//        numbers.add(2);  numbers.add(2);  numbers.add(3);  numbers.add(4);  numbers.add(5);  numbers.add(6);
//
//        for(int i =0;i<numbers.size();i++)
//        {
//            if(numbers.get(i)%2==0)
//            {
//                numbers.remove(i);
//                 i--; // i-- ,  because after each removal list shirinks by 1 position from right to left.
//                //So the next element will be moved to index-1 position
//            }
//        }
//
//        System.out.println(numbers);




        // 1. Creating ArrayList
        ArrayList<Integer> list = new ArrayList<>();

        // 2. add(E e) → add element at end
        list.add(10);
        list.add(20);

        // 3. add(int index, E element)
        list.add(1, 15); // insert at index

        // 4. get(int index)
        int val = list.get(0);

        // 5. set(int index, E element)
        list.set(0, 100);

        // 6. remove(int index)
        list.remove(1);

        // 7. remove(Object o)
        list.remove(Integer.valueOf(20));

        // 8. size()
        int size = list.size();

        // 9. isEmpty()
        boolean empty = list.isEmpty();

        // 10. contains(Object o)
        boolean hasValue = list.contains(100);

        // 11. clear()
        list.clear();

        // 12. addAll(Collection c)
        ArrayList<Integer> list1 = new ArrayList<>(Arrays.asList(1,2,3));
        ArrayList<Integer> list2 = new ArrayList<>(Arrays.asList(4,5,6));
        list1.addAll(list2);

        // 13. addAll(int index, Collection c)
        list1.addAll(1, list2);

        // 14. removeAll(Collection c)
        list1.removeAll(list2);

        // 15. retainAll(Collection c)
        list1.retainAll(list2);

        // 16. indexOf(Object o)
        int index = list1.indexOf(5);

        // 17. lastIndexOf(Object o)
        int lastIndex = list1.lastIndexOf(5);

        // 18. toArray()
        Object[] arr = list1.toArray();

        // 19. iterator()
        Iterator<Integer> it = list1.iterator();
        while(it.hasNext()) {
            System.out.println(it.next());
        }

        // 20. forEach()
        list1.forEach(n -> System.out.println(n));

        // 21. sort()
        list1.sort(null); // natural order

        // 22. Collections.sort()
        Collections.sort(list1);

        // 23. Collections.reverse()
        Collections.reverse(list1);

        // 24. Collections.max()
        int max = Collections.max(list1);

        // 25. Collections.min()
        int min = Collections.min(list1);

        // 26. ensureCapacity()
        list1.ensureCapacity(100);

        // 27. trimToSize()
        list1.trimToSize();

        // 28. subList(fromIndex, toIndex)
        List<Integer> sub = list1.subList(0, 2);

    }
    }

