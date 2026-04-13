import java.util.Map;
import java.util.NavigableMap;
import java.util.TreeMap;

class Car
{
    private int tyres;
    private String color;

    public Car(int tyres, String color) {
        this.tyres = tyres;
        this.color = color;
    }

    public int getTyres() {
        return tyres;
    }

    public void setTyres(int tyres) {
        this.tyres = tyres;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    @Override
    public String toString() {
        return "Car{" +
                "tyres=" + tyres +
                ", color='" + color + '\'' +
                '}';
    }
}
public class TreeMapImpl {
    public static void main(String[] args) {

        //TreeMap implements Navigable Map (I) which extends SortedMap (I)
        //It converts the data in to sorted format based on Key.
        //You can provide  Comparator in the contructor for custom sorting
        //If key is an user defined Object , have to  provide comparator in the Constructor or
        //Implement Comparable and Override compareTo()
        //Otherwise exception will be thrown.
        //Internally it uses Red-Black Tree (self-balancing) to store data in sorted manner

        NavigableMap<Car,Integer> treeMap = new TreeMap<>((a,b)->a.getTyres()-b.getTyres());
        treeMap.put(new Car(4,"RED"),100);
        treeMap.put(new Car(2,"BLACK"),120);
        treeMap.put(new Car(8,"BLACK"),50);
        treeMap.put(new Car(12,"RED"),35);
        treeMap.put(new Car(3,"YELLOW"),80);




        System.out.println(treeMap.lowerEntry(new Car(3,"RED"))); //returns the max key object below the provided entry
        System.out.println(treeMap.descendingMap()); //Gives a NavigableMap after reversing the whole map
        System.out.println(treeMap.headMap(new Car(4,"RED"),true));
        //Returns the Map upto the given object ( if inclusive = true ) . If false excludes the given object.

        System.out.println(treeMap);

    }
}