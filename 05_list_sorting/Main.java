import java.util.ArrayList;
import java.util.Collections;

public class Main{
    public static void main(String[] args){
        ArrayList<String> car=new ArrayList<String>();
        car.add("VOlvo");
        car.add("bmw");
        car.add("ford");
        car.add("audi");
        car.add("benz");
        Collections.sort(car);
        for(String i:car){
            System.out.println(i);
        }
        System.out.println();
        /////reverse order/////
        Collections.sort(car,Collections.reverseOrder());
        
        for(String i:car){
            System.out.println(i);
        }
    }
}