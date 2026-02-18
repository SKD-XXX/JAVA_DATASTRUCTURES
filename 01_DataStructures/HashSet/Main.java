import java.util.HashSet;
public class Main{
    public static void main(String[] args){
        HashSet<String> cars= new HashSet<String>();
        cars.add("bmw");
        cars.add("bmw");
        cars.add("volvo");
        cars.add("mazda");
        cars.add("audi");
        System.out.println(cars);
    }
}