import java.util.*;
public class Iterating {
    public static void main(String[] args){
        ArrayList<String> colors=new ArrayList<>();
        colors.add("Red");
        colors.add("Green");
        colors.add("Blue");
        System.out.println(colors);
        
        for(String i:colors){ //using for-each
            System.out.println(i);
        } 
        System.out.println();
        Iterator<String> it=colors.iterator();
        while(it.hasNext()){
            System.out.println(it.next());
        }
    }
}