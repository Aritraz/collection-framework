import java.util.concurrent.ConcurrentHashMap;

public class ConcurrentHashMapImpl {
    public static void main(String[] args) {
        ConcurrentHashMap<Integer,String> map = new ConcurrentHashMap<>();
        //Upto java 7 concurrent hashmaps worked on segment locking .
        //the whole internal array was divided into 16 segments
        //and only the segment going through write/read operation is being locked .
        //Other segments are free .
        //This performs better that HashTable -> HashTable is a legacy class
        //HashTable is thread safe , it acquires lock even in map.get() also
        //thats why it is slow . To overcome this issue we introduce ConcurrentHashMap
        //But the segment locking in java 7 is also having scalability issue.
        //Suppose the size of the map is huge , in that case in will divide the internal array into
        //16 segments , but each segment will be very broad .

        //From java 8 onwards , ConcurrentHashMap doesnt use segment locking .
        //Instead it uses Compare and swap Approach. No locking is required untill and unless
        //Resizing or collision.

        //Thread-A sees variable X->40  ( suppose Thread-A needs to update the value to 50)
        //Instead of locking it will recheck during value assignment that
        //if x = 40 ? change to 50 : (else) keep the value to 40 ( recheck again )
        //means suppose in between other thread change the value to 42
        //Now Thread-A will retry , this time it will check while assigment
        //if x = 42 ? change to 50 : ( else ) keep it as 42 .....

        //It may seem like this way there will be infinite loop.But Thread retries on incremental
        //waiting period. It waits for some time before retrying again like this .
         map.put(1,"Java");
         map.put(2,"Python");
         map.put(3,"Node");
         map.put(4,"Angular");




    }
}