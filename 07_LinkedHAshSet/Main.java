import java.util.LinkedHashSet;

public class Main{
    public static void main(String[] args){
        LinkedHashSet<String> car=new LinkedHashSet<String>();
        car.add("volvo");
        car.add("bmw");
        car.add("audi");
        car.add("benz");
        car.add("nissan");
        car.add("cadilac");
        car.add("benz");
        
        System.out.println(car);
        for (String i:car){
            System.out.println(i);
        }
        System.out.println(car.contains("nissan"));
        System.out.println(car.remove("nissan"));
        System.out.println(car.size());
        System.out.println(car);
    }
}