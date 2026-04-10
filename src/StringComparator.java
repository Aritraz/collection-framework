import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;



class StringComparatorImpl implements Comparator<String>
{

    @Override
    public int compare(String o1, String o2) {

        //compareTo is a String class method which returns
        // the value 0 if the argument string is equal to this string;
        // a value less than 0 if this string is lexicographically less than the string argument;
        // and a value greater than 0 if this string is lexicographically greater than the string argument.
       return o1.compareTo(o2);
    }
}
public class StringComparator {
    public static void main(String[] args) {
        List<String> allNames = new ArrayList<>();
        allNames.add("Sutapa");
        allNames.add("Rohulla");
        allNames.add("Aranya");
        allNames.add("Arup");
        allNames.add("Zakir");

        allNames.sort(new StringComparatorImpl());
        System.out.println(allNames); //[Aranya, Arup, Rohulla, Sutapa, Zakir]
    }
}
