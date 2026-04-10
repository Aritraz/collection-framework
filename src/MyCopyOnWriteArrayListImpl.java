import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.concurrent.CopyOnWriteArrayList;

public class MyCopyOnWriteArrayListImpl {
    public static void main(String[] args) {
//        ArrayList<Integer> list = new ArrayList<>();
//        list.add(10);
//        list.add(20);
//        list.add(30);
//        list.add(40);
//        list.add(50);
//
//        //NOTE ONLY WHILE USING LIST_ITERATOR OR FOR-EACH LOOP , NORMAL FOR-LOOP WILL WORK FINE
//        for(Integer i : list)
//        {
//            if(i%2!=0)
//            {
//                list.set(listTwo.indexOf(i),i*2);//Writing in the list while reading will throw concurrentmodficationexception
//            }
//        }

        //SOLUTION - USE COPYONWRITEARRAYLIST
        //WHILE WRITING IT CREATES ONE COPY OF THE LIST , WRITES ON IT AND REPLACE THE REFERENCE
        //WITH THE ACTUAL LIST ONCE WRITING IS DONE . TRAVERSAL HAPPENS IN THE OLD LIST
        //WRITNG HAPPENS IN THE COPY
//
        CopyOnWriteArrayList<Integer> listTwo = new CopyOnWriteArrayList<>();
        listTwo.add(5);
        listTwo.add(7);
        listTwo.add(40);
        listTwo.add(46);

        for(Integer element : listTwo)
        {

            if(element%2!=0)
            {
                listTwo.set(listTwo.indexOf(element),element*2);
            }
        }

        System.out.println(listTwo);
    }
}
