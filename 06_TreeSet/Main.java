import java.util.TreeSet;
public class Main{
    public static void main(String[] args){
        TreeSet<String> car =new TreeSet<String>();
        TreeSet<Integer> num =new TreeSet<Integer>();
        car.add("volvo");
        car.add("bmw");
        car.add("audi");
        car.add("benz");
        car.add("nissan");
        car.add("cadilac");
        car.add("benz");
        num.add(5);
        num.add(48);
        num.add(28);
        num.add(38);
        num.add(9);
        System.out.println(car);
        System.out.println(num);
        for(String i:car){
            System.out.println(i);
        }
        for(int i:num){
            System.out.println(i);
        }
        System.out.println(car.contains("nissan"));
        System.out.println(car.remove("nissan"));
        System.out.println(car.size());
        System.out.println(car);
        
        
    }
}