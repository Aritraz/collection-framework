import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

class ComparatorImpl implements Comparator<Integer>{

    @Override
    public int compare( Integer o1, Integer o2) {

        // If return is negative (-1) -> o1 comes first
        // If return is positive (+1) -> o2 comes first
        // If return is Zero (0) ->     Both are equal
        //Based on your need return the values .
        //i.e if you want next element to come at first return 1
        //if you want first element to come first return -1
        if(o1>o2)
        {
            return -1;
        }
        else if ( o2>o1)
        {
            return 1;
        }
        else
            return 0;
    }
}

public class MyComparator {
    public static void main(String[] args) {

        List<Integer> allNo = new ArrayList<>();
        allNo.add(100);allNo.add(00);allNo.add(25);allNo.add(1002);allNo.add(-8);

        allNo.sort(new ComparatorImpl());
        System.out.println(allNo);

    }
}
