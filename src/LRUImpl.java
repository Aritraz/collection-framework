import java.util.LinkedHashMap;
import java.util.Map;

//Implementing LRUCache , whenever capacity exceeds it deletes the least accessed element by default
 class LRUCache<Integer, String> extends LinkedHashMap<Integer , String> {

  private int capacity;
  private float loadFactor;
  private boolean accessOrder;

 public LRUCache(int capacity , float loadFactor , boolean accessOrder)
  {
   super(capacity,loadFactor,accessOrder);
   this.capacity=capacity;
   this.loadFactor=loadFactor;
   this.capacity=capacity;
  }

  //Have to implement this for auto deletion of least accessed element
  @Override
  protected boolean removeEldestEntry(Map.Entry<Integer, String> eldest) {
   return size()>capacity; // when size of the LinkedHashMap exceeds capacity (here 2) least accessed
   //element will be deleted
  }

}

public class LRUImpl
{
 public static void main(String[] args) {

   LRUCache<Integer,String> cache = new LRUCache<>(2,0.75f,true);
   cache.put(1,"Java");
   cache.put(2,"Collection");

  System.out.println(cache);

  cache.put(3,"node"); //The moment I add node , Java will be removed because capacity is 2 .
  //Collection will come at first position.
  System.out.println(cache);

 }
}
