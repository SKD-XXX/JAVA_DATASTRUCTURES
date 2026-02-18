import java.util.HashSet;
public class Mainn{
    public static void main(String[] args){
        HashSet<Integer> num= new HashSet<Integer>();
        num.add(4);
        num.add(7);
        num.add(8);
        System.out.println(num);
        for(int i: num){
            System.out.println(i);
        }
        
        for(int i=1;i<=10;i++){
            if(num.contains(i)){
                System.out.println(i+" was found in the set");
            }else{
                System.out.println(i+" was not found in the set");
            }
        }
    }
}