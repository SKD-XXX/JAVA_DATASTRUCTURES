import java.util.HashSet;

public class Main{
    public static void main(String[] args){
        HashSet<String> car=new HashSet<String>();
        car.add("volvo");
        car.add("bmw");
        car.add("audi");
        car.add("benz");
        car.add("nissan");
        car.add("cadilac");
        car.add("benz");
        System.out.println(car);
        
        System.out.println(car.contains("bmw"));
        System.out.println(car.remove("benz"));
        System.out.println(car.size());
        
        System.out.println(car);
        
        for(String i:car){
            System.out.println(i);
        }
        
    }
}