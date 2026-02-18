import java.util.ArrayList;

public class Main{
    public static void main(String[] args){
        ArrayList<String> car =new ArrayList<String>();
        car.add("VOlvo");
        car.add("bmw");
        car.add("ford");
        car.add("audi");
        car.add("benz");
        System.out.println(car);
        car.add(0,"nissan");
        System.out.println(car);
        System.out.println(car.get(1)); //accessELement
        System.out.println(car.set(3,"koeniseg"));//changeElement
        System.out.println(car.remove(2));//remove
        System.out.println(car.size());//size
        // car.clear();
    }
}