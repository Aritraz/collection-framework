import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class HashMapImpl {
    public static void main(String[] args) {
        Map<Integer,String> students = new HashMap<>();

        students.put(1,"Aritra");
        students.put(20,"Subham");
        students.put(68,"Manoj");
        students.put(98,"Apurba");
        students.put(98,"Anuj"); // Apurba will be replaced by Anuj , because keu is unique .
        students.put(null,"Ratna");//map accepts one null value as key .
        //Iterate Over Map
        //keySet() method provides a Set of keys from the map
       Set<Integer> keySet =  students.keySet();
       System.out.println(keySet); // [1,20,68,98]
        //Now we can iterate
       for(Integer key : keySet)
       {
           System.out.println(students.get(key));
       }
        //entrySet() converts the map into a set .
       Set<Map.Entry<Integer,String>> entrySet = students.entrySet();
        System.out.println(entrySet);

        for(Map.Entry<Integer,String> set : entrySet)
        {
            System.out.println(set.getKey() + "->" + set.getValue());
        }

//        put(k, v) — insert or overwrite put
          students.put(98,"Amrit"); //If 98 is not present it adds the k-v to map , if present replace the value

//        putIfAbsent(k, v) — insert only if key missing
          students.putIfAbsent(98,"Mithun");
//        get(k) — retrieve value, null if missing
            students.get(98);
//        getOrDefault(k, d) — retrieve value, default if missing
         students.getOrDefault(98,"Not Exists");
//        containsKey(k) — check if key exists — O(1)
         students.containsKey(98);
//        containsValue(v) — check if value exists — O(n)
        students.containsValue("MIthun");
//        remove(k) — delete by key
//        remove(k, v) — delete only if key and value both match
//        replace(k, v) — update existing key
//        replace(k, old, new) — update only if current value matches
//        size() — number of entries
//        isEmpty() — check if map is empty
//        clear() — remove all entries
//        keySet() — get all keys
//        values() — get all values
//        entrySet() — get all key-value pairs
//        forEach() — iterate with lambda
//        compute() — update value using a function
//        computeIfAbsent() — insert using function only if key missing
//        merge() — insert or combine values using a function

    }
}
