import java.util.LinkedList;

public class Methods {
    public static void main(String[] args){
        LinkedList<String> car=new LinkedList<String>();
        car.add("VOlvo");
        car.add("bmw");
        car.add("ford");
        car.add("audi");
        car.add("benz");
        System.out.println(car);
        car.addFirst("rolsroyce");
        car.addLast("lambo");
        System.out.println(car);
        car.removeFirst();
        car.removeLast();
        System.out.println(car);
        System.out.println(car.getFirst());
        System.out.println(car.getLast());
        
        /*LinkedList<Integer> num=new LinkedList<Integer>();
        num.add(5);
        num.add(48);
        num.add(28);
        num.add(38);
        num.add(9);
        System.out.println(num);*/
    }
}