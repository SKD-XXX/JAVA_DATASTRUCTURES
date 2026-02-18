import java.util.*;
public class Sorting {
    public static void main(String[] args){
        ArrayList<Integer> num=new ArrayList<>();
        num.add(5);
        num.add(1);
        num.add(7);
        num.add(9);
        num.add(3);
        System.out.println(num);
        
        Collections.sort(num);//ascending
        System.out.println(num);
        
        Collections.sort(num,Collections.reverseOrder()); //descending
        System.out.println(num);
        
    }
}