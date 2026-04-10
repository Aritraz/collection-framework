import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

class Student
{
    private int marks;
    private String name;


    public Student()
    {

    }

    public Student(int marks , String name)
    {
        this.name=name;
        this.marks=marks;
    }
    public String getName()
    {
        return this.name;
    }
    public int getMarks()
    {
        return this.marks;
    }
    public void setName(String name)
    {
        this.name=name;
    }
    public void setMarks(int marks)
    {
        this.marks=marks;
    }

    @Override
    public String toString() {
        return "Student{" +
                "marks=" + marks +
                ", name='" + name + '\'' +
                '}';
    }
}

public class ObjectComparator {
    public static void main(String[] args) {

        List<Student> allStuds = new ArrayList<Student>();
        allStuds.add(new Student(25,"Dashi"));
        allStuds.add(new Student(90,"kash"));
        allStuds.add(new Student(88,"vaishali"));
        allStuds.add(new Student(70,"Manav"));
        allStuds.add(new Student(70,"Banty"));

        //Sort the students based on their marks in descending order , if marks same based on
        //name in ascending order

        allStuds.sort(new MyObjectComparator());

        System.out.println(allStuds);




    }
}


class MyObjectComparator implements Comparator<Student>{

    @Override
    public int compare(Student o1, Student o2) {
            if(o1.getMarks()>o2.getMarks())
            {
                return -1;
            }
            else if ( o1.getMarks()<o2.getMarks())
            {
                return 1;
            }
            else {
                return o1.getName().compareTo(o2.getName());
            }
    }
}
