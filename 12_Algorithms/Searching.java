import java.util.*;
public class Searching {
    public static void main(String[] args){
        ArrayList<String> name=new ArrayList<String>();
        name.add("skd");
        name.add("anju");
        name.add("preeti");
        name.add("tanu");
        System.out.println(name);
        
        Collections.sort(name); //must be sorted first
        int index=Collections.binarySearch(name,"anju");
        System.out.println("anju is at index:"+index);
    }
}