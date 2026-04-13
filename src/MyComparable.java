import java.util.ArrayList;
import java.util.List;

class Employee implements Comparable<Employee>
{
    private String name;
    private int yoe;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getYoe() {
        return yoe;
    }

    public void setYoe(int yoe) {
        this.yoe = yoe;
    }

    public Employee(String name, int yoe) {
        this.name = name;
        this.yoe = yoe;
    }

    public Employee()
    {

    }

    @Override
    public String toString() {
        return "Employee{" +
                "name='" + name + '\'' +
                ", yoe=" + yoe +
                '}';
    }

    @Override
    public int compareTo(Employee o) {
        return this.yoe > o.yoe ? -1 : (this.yoe<o.yoe ? 1 : 0); // Big to Small ( descending )

    }
}


public class MyComparable {
    public static void main(String[] args) {

        List<Integer> yoe = new ArrayList<>();
        yoe.add(1);  yoe.add(5); yoe.add(8);
        yoe.sort(null); // Natural Ordering ( [1,5,8] ) No error because predefined classes like Integer .... implements Comparable bydefualt so they have compareTo() implemented .
        //For Custom Sort we use Comparator .
        System.out.println(yoe);

        //But what if we create our own class and try sort in natural order?
        List<Employee> allEmp = new ArrayList<>();
        allEmp.add(new Employee("Aritra",2));
        allEmp.add(new Employee("Ranjan",3));
        allEmp.add(new Employee("Sayan",4));

        allEmp.sort(null); //Trying natural order on user defined object ( not implements comparable by default )
        //EXCEPTION !!!! class Employee cannot be cast to class java.lang.Comparable

        //SO for predefined classes like Integer , Float they already implements Comparable have the compareTo() method implemented so natural sorting
        //Works on them . For Custom Sort You have to create Comparator and Override compare() method.

        //For user defined classes like Employee , Student , for natural sorting must implement Comparable and implement compareTo() method.
        //For custom sort use Comparator.
        System.out.println(allEmp);



    }
}
