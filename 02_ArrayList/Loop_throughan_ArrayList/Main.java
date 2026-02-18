import java.util.ArrayList;
public class Main{
    public static  void main(String[] args){
        ArrayList<String> car=new ArrayList<String>();
        car.add("VOlvo");
        car.add("bmw");
        car.add("ford");
        car.add("audi");
        car.add("benz");
        for(int i=0;i<car.size();i++){
            System.out.println(car.get(i));
        }
        System.out.println();
        for(String i:car){
            System.out.println(i);
        }
        System.out.println();
        ArrayList<Integer> num=new ArrayList<Integer>();
        num.add(5);
        num.add(48);
        num.add(28);
        num.add(38);
        num.add(9);
        for(int i:num){
            System.out.println(i);
        }
    }
}