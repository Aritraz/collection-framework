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
    }
}
