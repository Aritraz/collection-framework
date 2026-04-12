import java.util.LinkedHashMap;
import java.util.Set;

public class MyLinkedHashMap {
    public static void main(String[] args) {
        //Unlike HashMap , LinkedHashMap follows insertion order
        //Its constructor takes 3 arg. Capacity , Load Factor and accessOrder ( boolean ( true/false ) )
        //Internally it uses double linked list.( inside the bucket array )
        //LinkedHashMap is also not thread safe like HashMap
        LinkedHashMap<Integer,String> map = new LinkedHashMap<>(20,0.75f,true);
        //By default accessOrder is false means it follows insertion order.
        //If you change it to true : accessOrder becomes activated.
        //Means which ever element will you access will go at the end.
        //Why this behavior?
        //To keep track the least used element easily .
        //Most accessed elements will go to back so the least access element will be at start.
        //SO you can remove that easily
        //Usefull for implementing cache logic.
        //For example. We can implement cacje logic like if capacity is full remove the least access element.

        map.put(1,"Java");
        map.put(2,"Spring-Boot");
        map.put(3,"Spring-Security");
        map.put(4,"Angular");

        System.out.println(map); //{1=Java, 2=Spring-Boot, 3=Spring-Security, 4=Angular}

        //Now access Java , it will go at the end.
        map.get(1);
        System.out.println(map); //{2=Spring-Boot, 3=Spring-Security, 4=Angular, 1=Java}

        //Lets access all the elements frequently and pring the map , you can see the least accessed at start index
        map.get(2);
        map.get(1);
        map.get(3);

        System.out.println(map);//{4=Angular, 2=Spring-Boot, 1=Java, 3=Spring-Security}

        map.putIfAbsent(4,"React");
        System.out.println(map); //Not added React beacuse key 4 is already present
        System.out.println(map.getOrDefault(5,"default-value"));

        Set<Integer> allKeys =   map.keySet();
         for(Integer key : allKeys)
         {
             System.out.println(map.get(key));
             // Concurrent modification exception
             //Because we set accessOrder as true , so while getting an element it will try to
             //move the least accessed element at start means modification while traversing
         }





    }
}
