import java.util.ArrayList;
import java.util.Iterator;
public class Main{
    public static void main(String[] args){
        ArrayList<String> people=new ArrayList<String>();
        people.add("skd");
        people.add("rajkumar");
        people.add("janki");
        people.add("anju");
        people.add("preeti");
        people.add("tanu");
        //iterator
        Iterator<String> it=people.iterator();
        //print the first item
        System.out.println(it.next());
        
        //loop through collection
        while(it.hasNext()){
            System.out.println(it.next());
        }
        
        ArrayList<Integer> num=new ArrayList<Integer>();
        num.add(98);
        num.add(45);
        num.add(68);
        num.add(36);
        num.add(56);
        Iterator<Integer> itt=num.iterator();
        while(itt.hasNext()){
            Integer i=itt.next();
            if(i<50){
                itt.remove(); //remove items from collection
            }
        }
        System.out.println(num);
    }
}