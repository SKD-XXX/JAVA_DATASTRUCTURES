/*The Collections class contains many more algorithms, such as:

Collections.max() - find the largest element
Collections.min() - find the smallest element
Collections.shuffle() - randomly shuffle elements
Collections.frequency() - count how many times an element appears
Collections.swap() - swap two elements in a list*/
import java.util.*;
public class CollectionsAlgo {
    public static void main(String[] args){
        System.out.println("--- Collections.max/min() ---\n");
        ArrayList<Integer> num=new ArrayList<>();
        num.add(5);
        num.add(1);
        num.add(7);
        num.add(3);
        num.add(9);
        // System.out.println(num);
        for(Integer i:num){
            System.out.println("numbers: "+i);
        }
        System.out.println("Max: "+Collections.max(num));
        System.out.println("Min: "+Collections.min(num));
        
        System.out.println("\n--- Collections.shuffle() ---\n");
        ArrayList<String> cards=new ArrayList<>();
        cards.add("Ace");
        cards.add("King");
        cards.add("Queen");
        cards.add("Jack");
        System.out.println("cards: "+cards);
        Collections.shuffle(cards);
        System.out.println(cards);

        System.out.println("\n--- Collections.frequency() ---\n");
        ArrayList<String> fruits=new ArrayList<>();
        fruits.add("Apple");
        fruits.add("Banana");
        fruits.add("Orange");
        fruits.add("Banana");
        fruits.add("Mango");
        System.out.println("fruits: "+fruits);
        int count=Collections.frequency(fruits,"Banana");
        System.out.println("Banana appears: "+count+" times");
        
        System.out.println("\n--- Collections.swap() ---\n");
        Collections.swap(fruits,0,2);
        System.out.println("fruits after swapping first and third element: \n"+fruits);
        
    }
}