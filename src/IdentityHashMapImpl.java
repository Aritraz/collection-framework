import java.util.HashMap;
import java.util.IdentityHashMap;

public class IdentityHashMapImpl {
    public static void main(String[] args) {
        HashMap<String , String> hashMap = new HashMap<>();
        String keyOne = new String("Key1");
        String keyTwo = new String("Key1");
        //To generate HashValue it will take hashCode() method of String class
        //So HashValue of Key1 will be same for both
        //Treat as same , so instead of keeping 2 separate entry
        //Key1 value will be replaced by Value2
        hashMap.put(keyOne,"Value1"); //
        hashMap.put(keyTwo,"Value2");

        System.out.println(hashMap); //{Key1=Value2}

        //ToDO HOW TO SOLVE THIS?
        //BY USING IDENTITYHASHMAP
        //In IdentityHashMap the Hash code is generated via hashCode() method of Object class
        //no matter hashCode() is present inside key class or not.
        //hashCode() method of object class uses memory location for generating hash Value
        //So no matter the key is same or not , memory location will be different for keys.
        //So hash code will be different so index will be different . so will store both the k-v pair
        //EVEN IF IT GENERATES SAME HASHCODE , WHEN CHECKING FOR THE VALUE IT DOESNOT USE .equals()
        //method , instead uses == opereator which again checks based on location not content.
        //So even if values are also same will treat as different value.

        IdentityHashMap<String , String> identityHashMap = new IdentityHashMap<>();

        System.out.println(System.identityHashCode(keyOne)); //1791741888
        System.out.println(System.identityHashCode(keyTwo)); //1595428806

        System.out.println(keyOne.hashCode()); //2335186
        System.out.println(keyTwo.hashCode()); //2335186

        identityHashMap.put(keyOne,"Value1");
        identityHashMap.put(keyTwo,"Value2");

        System.out.println(identityHashMap); //{Key1=Value1, Key1=Value2}




    }
}