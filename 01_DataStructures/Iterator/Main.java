

import java.util.ArrayList;
import java.util.Iterator;

public class Main{
    public static void main(String[] args){
        
        ArrayList<String> car=new ArrayList<String>();
        car.add("bwm");
        car.add("ford");
        car.add("dirft");
        car.add("cruze");
        
        Iterator<String> it=car.iterator();
        
        while(it.hasNext()){
            System.out.println(it.next());
        }
    }
}